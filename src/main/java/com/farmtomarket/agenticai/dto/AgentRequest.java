package com.farmtomarket.agenticai.dto;

public class AgentRequest {
	private String farmerId;
    private String crop;
    private double qtyQtl;
    private LocationDTO location;
    private double expectedPricePerQtl;

    public String getFarmerId() { return farmerId; }
    public void setFarmerId(String farmerId) { this.farmerId = farmerId; }

    public String getCrop() { return crop; }
    public void setCrop(String crop) { this.crop = crop; }

    public double getQtyQtl() { return qtyQtl; }
    public void setQtyQtl(double qtyQtl) { this.qtyQtl = qtyQtl; }

    public LocationDTO getLocation() { return location; }
    public void setLocation(LocationDTO location) { this.location = location; }

    public double getExpectedPricePerQtl() { return expectedPricePerQtl; }
    public void setExpectedPricePerQtl(double expectedPricePerQtl) { this.expectedPricePerQtl = expectedPricePerQtl; }

}
