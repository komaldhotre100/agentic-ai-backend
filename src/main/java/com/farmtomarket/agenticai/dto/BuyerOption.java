package com.farmtomarket.agenticai.dto;

public class BuyerOption {
	private String buyerId;
    private String buyerName;
    private double offeredPricePerQtl;
    private double distanceKm;
    private double transportCostTotal;
    private double expectedProfitTotal;
    private String feasibility;
    private String reason;
    
    public String getBuyerId() { return buyerId; }
    public void setBuyerId(String buyerId) { this.buyerId = buyerId; }

    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

    public double getOfferedPricePerQtl() { return offeredPricePerQtl; }
    public void setOfferedPricePerQtl(double offeredPricePerQtl) { this.offeredPricePerQtl = offeredPricePerQtl; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }

    public double getTransportCostTotal() { return transportCostTotal; }
    public void setTransportCostTotal(double transportCostTotal) { this.transportCostTotal = transportCostTotal; }

    public double getExpectedProfitTotal() { return expectedProfitTotal; }
    public void setExpectedProfitTotal(double expectedProfitTotal) { this.expectedProfitTotal = expectedProfitTotal; }

    public String getFeasibility() { return feasibility; }
    public void setFeasibility(String feasibility) { this.feasibility = feasibility; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

}
