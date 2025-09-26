package com.farmtomarket.agenticai.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.farmtomarket.agenticai.dto.AdvisoryResponse;
import com.farmtomarket.agenticai.dto.AgentRequest;
import com.farmtomarket.agenticai.dto.LocationDTO;
import com.farmtomarket.agenticai.dto.TraceEntry;
import com.farmtomarket.agenticai.model.Farmer;
import com.farmtomarket.agenticai.tool.LLMClient;

@Service
public class AdvisoryService {
	
	private final WeatherService weatherService;
    private final MarketPriceService marketPriceService;
    private final PriceTrendService priceTrendService;
    private final StorageCostService storageCostService;
    private final LLMClient llmClient;
    private final KnowledgeBaseService knowledgeBaseService;

    public AdvisoryService(WeatherService weatherService,
                           MarketPriceService marketPriceService,
                           PriceTrendService priceTrendService,
                           StorageCostService storageCostService,
                           LLMClient llmClient,
                           KnowledgeBaseService knowledgeBaseService){
        this.weatherService = weatherService;
        this.marketPriceService = marketPriceService;
        this.priceTrendService = priceTrendService;
        this.storageCostService = storageCostService;
        this.llmClient = llmClient;
        this.knowledgeBaseService = knowledgeBaseService;
    }
    
    public AdvisoryResponse generateAdvisory(AgentRequest req) {
        // Ensure farmer exists
        Farmer farmer = knowledgeBaseService.saveFarmerIfNotExists(req.getFarmerId(), "Demo Farmer");

        // Weather risk
        String weatherRisk = weatherService.checkWeatherRisk(req.getLocation().getLat(), req.getLocation().getLon());

        // Current market price
        double currentPrice = marketPriceService.getAvgPricePerQtl(req.getCrop());

        // Predicted price trend
        double predictedPrice = priceTrendService.predictPrice(req.getCrop(), req.getStorageDays());

        // Compute storage profit/loss
        double storageProfitImpact = storageCostService.computeStorageImpact(req.getQtyQtl(), req.getStorageCostPerQtl(), predictedPrice, currentPrice);

     // Decide action
        String action;
        if (weatherRisk.equals("High risk") || storageProfitImpact < 0) {
            action = "Sell";
        } else if (predictedPrice > currentPrice) {
            action = "Store";
        } else {
            action = "Harvest";
        }

        // Generate reasoning trace
        List<TraceEntry> trace = llmClient.createReasoningTraceForAdvisory(req, currentPrice, predictedPrice, weatherRisk, storageProfitImpact, action);

        // Build response
        AdvisoryResponse response = new AdvisoryResponse();
        response.setAction(action);
        response.setExpectedProfitPerQtl(Math.round(Math.max(currentPrice, predictedPrice) - req.getStorageCostPerQtl()));
        response.setRiskAlert(weatherRisk);
        response.setReasoningTrace(trace);

        return response;
    }
    
    public String generateActionableAdvice(String crop, double qtyQtl, double storageCostPerQtl, int storageDays, LocationDTO location) {
        String weatherRisk = weatherService.checkWeatherRisk(location.getLat(), location.getLon());
        double currentPrice = marketPriceService.getAvgPricePerQtl(crop);
        double futurePrice = currentPrice + 0; // placeholder for trend prediction

        double profitIfStored = futurePrice - storageCostPerQtl;
        String advice = "";

        if(weatherRisk.contains("High")) {
            advice = "Sell " + crop + " within " + storageDays + " days to avoid rain damage; storing will reduce your profit by ₹" + (int) storageCostPerQtl + "/qtl.";
        } else if(profitIfStored > currentPrice) {
            advice = "You can store " + crop + " for " + storageDays + " days to gain extra profit of ₹" + (int)(profitIfStored - currentPrice) + "/qtl.";
        } else {
            advice = "Sell " + crop + " now for maximum profit.";
        }

        return advice;
    }

}
