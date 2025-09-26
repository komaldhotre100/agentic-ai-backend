package com.farmtomarket.agenticai.dto;

import java.util.List;

public class AdvisoryResponse {
	
	private String action; // "Sell", "Store", "Harvest"
	private double expectedProfitPerQtl;
    private String riskAlert; // "High rainfall risk" or "Low risk"
    private List<TraceEntry> reasoningTrace;

    public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public double getExpectedProfitPerQtl() {
		return expectedProfitPerQtl;
	}
	public void setExpectedProfitPerQtl(double expectedProfitPerQtl) {
		this.expectedProfitPerQtl = expectedProfitPerQtl;
	}
	public String getRiskAlert() {
		return riskAlert;
	}
	public void setRiskAlert(String riskAlert) {
		this.riskAlert = riskAlert;
	}
	public List<TraceEntry> getReasoningTrace() {
		return reasoningTrace;
	}
	public void setReasoningTrace(List<TraceEntry> reasoningTrace) {
		this.reasoningTrace = reasoningTrace;
	}
	
}
