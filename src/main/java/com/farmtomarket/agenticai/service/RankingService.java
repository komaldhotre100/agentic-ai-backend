package com.farmtomarket.agenticai.service;

import com.farmtomarket.agenticai.dto.AgentRequest;
import com.farmtomarket.agenticai.dto.BuyerOption;
import com.farmtomarket.agenticai.model.Buyer;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RankingService {
	
	// compute expected profit total: (offered - marketAvg) * qty - transportTotal
    public double computeExpectedProfit(AgentRequest req, double marketAvg, Buyer buyer, double transportCostPerQtl) {
        double offered = buyer.getOfferedPricePerQtl();
        double qty = req.getQtyQtl();
        double grossPerQtl = offered - marketAvg; // simple baseline
        double grossTotal = grossPerQtl * qty;
        double transportTotal = transportCostPerQtl * qty;
        double net = grossTotal - transportTotal;
        // if negative, it's still a number but will be ranked lower
        return Math.round(net);
    }
    
    public List<BuyerOption> rankAndBuildOptions(AgentRequest req, List<BuyerOption> options) {
        // simple ranking: expectedProfitTotal desc
        return options.stream()
                .sorted(Comparator.comparingDouble(BuyerOption::getExpectedProfitTotal).reversed())
                .collect(Collectors.toList());
    }

}
