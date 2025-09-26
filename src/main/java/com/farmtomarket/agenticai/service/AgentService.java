package com.farmtomarket.agenticai.service;

import com.farmtomarket.agenticai.dto.*;
import com.farmtomarket.agenticai.model.Buyer;
import com.farmtomarket.agenticai.model.FarmerPreference;
import com.farmtomarket.agenticai.repository.FarmerPreferenceRepository;
import com.farmtomarket.agenticai.tool.LLMClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.farmtomarket.agenticai.model.Farmer;

@Service
public class AgentService {

    private final MarketPriceService marketPriceService;
    private final BuyerDirectoryService buyerDirectoryService;
    private final LogisticsService logisticsService;
    private final RankingService rankingService;
    private final LLMClient llmClient;
    private final WeatherService weatherService;
    private final KnowledgeBaseService knowledgeBaseService;
    private final FarmerPreferenceRepository preferenceRepository;
    private final PriceService priceService;

    public AgentService(MarketPriceService marketPriceService,
                        BuyerDirectoryService buyerDirectoryService,
                        LogisticsService logisticsService,
                        RankingService rankingService,
                        LLMClient llmClient,
                        WeatherService weatherService,
                        KnowledgeBaseService knowledgeBaseService,
                        FarmerPreferenceRepository preferenceRepository,PriceService priceService) {
        this.marketPriceService = marketPriceService;
        this.buyerDirectoryService = buyerDirectoryService;
        this.logisticsService = logisticsService;
        this.rankingService = rankingService;
        this.llmClient = llmClient;
        this.weatherService = weatherService;
        this.knowledgeBaseService = knowledgeBaseService;
        this.preferenceRepository = preferenceRepository;
        this.priceService = priceService;
    }

    public AgentResponse handleQuery(AgentRequest req) {
        //  Get market price
        double marketAvg = marketPriceService.getAvgPricePerQtl(req.getCrop());

        // Ensure farmer exists in DB
        Farmer farmer = knowledgeBaseService.saveFarmerIfNotExists(req.getFarmerId(), "Demo Farmer");

        //  Check weather risk
        String weatherRisk = weatherService.checkWeatherRisk(
                req.getLocation().getLat(),
                req.getLocation().getLon()
        );

        //  Find potential buyers
        List<Buyer> buyers = buyerDirectoryService.findBuyers(req.getCrop(), req.getLocation(), req.getQtyQtl());

        List<BuyerOption> options = new ArrayList<>();
        for (Buyer b : buyers) {
            double distance = logisticsService.computeDistanceKm(req.getLocation(), b.getLocation());
            double costPerQtl = logisticsService.estimateCostPerQtl(distance, req.getQtyQtl());
            double transportTotal = Math.round(costPerQtl * req.getQtyQtl());
            double netProfit = rankingService.computeExpectedProfit(req, marketAvg, b, costPerQtl);

            BuyerOption opt = new BuyerOption();
            opt.setBuyerId(b.getBuyerId());
            opt.setBuyerName(b.getBuyerName());
            opt.setOfferedPricePerQtl(b.getOfferedPricePerQtl());
            opt.setDistanceKm(Math.round(distance * 100.0) / 100.0);
            opt.setTransportCostTotal(transportTotal);
            opt.setExpectedProfitTotal(netProfit);
            String feasibility = req.getQtyQtl() < b.getMinQtyQtl()
                    ? "Low (min qty " + b.getMinQtyQtl() + ")"
                    : "High";
            opt.setFeasibility(feasibility);
            opt.setReason("Offers ₹" + (long) b.getOfferedPricePerQtl() +
                    "/qtl; transport ₹" + (long) transportTotal + " total.");

            options.add(opt);
        }

     //  Fetch past preferred buyers from knowledge base
        List<FarmerPreference> pastPrefs = preferenceRepository.findByFarmerIdAndCrop(farmer.getId(), req.getCrop());
        List<String> preferredBuyerIds = pastPrefs.stream()
                .map(pref -> pref.getBuyerId())
                .toList();

        // Mark preferred buyers
        for (BuyerOption opt : options) {
            if (preferredBuyerIds.contains(opt.getBuyerId())) {
                opt.setReason(opt.getReason() + " Preferred by farmer.");
            }
        }

        // Rank & sort
        List<BuyerOption> ranked = rankingService.rankAndBuildOptions(req, options);

        // Add comparative reasoning
        if (ranked.size() > 1) {
            BuyerOption top = ranked.get(0);
            BuyerOption second = ranked.get(1);

            double priceDiff = top.getOfferedPricePerQtl() - second.getOfferedPricePerQtl();
            double distDiff = second.getDistanceKm() - top.getDistanceKm();

            String reasoning = String.format(
                    "I chose %s because they offer ₹%.0f more per quintal and transport is %.2f km closer than %s.",
                    top.getBuyerName(),
                    priceDiff,
                    distDiff,
                    second.getBuyerName()
            );

            if (preferredBuyerIds.contains(top.getBuyerId())) {
                reasoning += " This buyer is also preferred by the farmer.";
            }

            top.setReason(reasoning);
        } else if (!ranked.isEmpty()) {
            BuyerOption best = ranked.get(0);
            best.setReason("Selected " + best.getBuyerName() + " as the only available option.");
            if (preferredBuyerIds.contains(best.getBuyerId())) {
                best.setReason(best.getReason() + " Preferred by farmer.");
            }
        }

        // Save top-ranked buyer as new preference
        if (!ranked.isEmpty()) {
            BuyerOption top = ranked.get(0);
            FarmerPreference pref = new FarmerPreference(farmer, req.getCrop(), top.getBuyerId());
            pref.setLastUsed(LocalDateTime.now());
            preferenceRepository.save(pref);
        }

        //  Build reasoning trace
        List<TraceEntry> trace = llmClient.createReasoningTrace(req, marketAvg);
        TraceEntry weatherTrace = new TraceEntry();
        weatherTrace.setStep("Weather Risk Analysis");
        weatherTrace.setText("Weather risk at location: " + weatherRisk);
        trace.add(weatherTrace);
        
     // 9. Build actionable advice
        String actionableAdvice = generateActionableAdvice(
                req.getCrop(),
                req.getQtyQtl(),
                req.getStorageCostPerQtl(),
                req.getStorageDays(),
                req.getLocation()
        );

        // Build response
        AgentResponse response = new AgentResponse();
        response.setOptions(ranked);
        response.setReasoningTrace(trace);
        response.setActionableAdvice(actionableAdvice);
        
        return response;
    }

    private String generateActionableAdvice(
            String crop,
            double qtyQtl,
            double storageCostPerQtl,
            int storageDays,
            LocationDTO location) {

        //  Get current market price (from PriceService)
        double currentMarketPrice = priceService.getCurrentPrice(crop, location.getCity()); 
        
        double storageCostPerQtlPerDay= 5.0;  // Rs. 5 per quintal per day
        
        // If frontend passed 0, set defaults
        if (storageDays <= 0) {
            storageDays = 3; // assume at least 3 days
        }

        // Calculate losses
        double storageLossPerQtl = storageCostPerQtlPerDay * storageDays;
        double totalStorageLoss = storageLossPerQtl * qtyQtl;


        //  Weather risk (from WeatherService)
        String weatherRisk = weatherService.checkWeatherRisk(location.getLat(), location.getLon());

        // Advice logic
        String advice = "Sell " + crop + " within " + storageDays + " days";

        if (weatherRisk.toLowerCase().contains("high")) {
            advice += " to avoid weather damage";
        }

        advice += "; storing will reduce your profit by ₹" + Math.round(storageLossPerQtl) + "/qtl "
                + "(total ₹" + Math.round(totalStorageLoss) + " for " + qtyQtl + " qtl).";

        return advice;
    }

}
