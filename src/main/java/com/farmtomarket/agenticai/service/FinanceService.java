package com.farmtomarket.agenticai.service;

import org.springframework.stereotype.Service;

import com.farmtomarket.agenticai.dto.AdvisoryResponse;
import com.farmtomarket.agenticai.dto.AgentRequest;
import com.farmtomarket.agenticai.dto.TraceEntry;

import java.util.ArrayList;
import java.util.List;

@Service
public class FinanceService {
	
	public AdvisoryResponse generateFinancialAdvisory(AgentRequest req) {

        // Estimate expected earnings
        double expectedEarnings = req.getQtyQtl() * 2200; //  current avg price per qtl

        // Match with loans/subsidies
        double loanAmount = Math.min(50000, expectedEarnings / 2); 
        double interestRate = 4.0; // %
        int repaymentMonths = 6;

        // Generate recommendation
        String recommendation = String.format(
            "You qualify for ₹%.0f Kisan Credit Loan at %.1f%% interest. Repayment starts post-harvest in %d months.",
            loanAmount, interestRate, repaymentMonths
        );
        
     // Build reasoning trace
        List<TraceEntry> trace = new ArrayList<>();
        trace.add(new TraceEntry("Earnings Calculation", "Expected earnings: ₹" + expectedEarnings));
        trace.add(new TraceEntry("Loan Matching", "Matched with loan: ₹" + loanAmount + " at " + interestRate + "%"));
        trace.add(new TraceEntry("Recommendation", recommendation));

        // Build response
        AdvisoryResponse response = new AdvisoryResponse();
        response.setAction("Financial Advisory");
        response.setExpectedProfitPerQtl(expectedEarnings / req.getQtyQtl()); // approx per qtl earning
        response.setRiskAlert("N/A"); // not applicable for finance
        response.setReasoningTrace(trace);

        return response;
    }

}
