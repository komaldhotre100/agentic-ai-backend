package com.farmtomarket.agenticai.dto;

public class AgentRequest {
	private String farmerId;
    private String crop;
    private double qtyQtl;
    private LocationDTO location;
    private double expectedPricePerQtl;
    
    private double storageCostPerQtl; 
    private int storageDays; 
    
    public double getStorageCostPerQtl() {
		return storageCostPerQtl;
	}
	public void setStorageCostPerQtl(double storageCostPerQtl) {
		this.storageCostPerQtl = storageCostPerQtl;
	}
	public int getStorageDays() {
		return storageDays;
	}
	public void setStorageDays(int storageDays) {
		this.storageDays = storageDays;
	}
	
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
