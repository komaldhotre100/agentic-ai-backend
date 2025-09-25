package com.farmtomarket.agenticai.model;

import com.farmtomarket.agenticai.dto.LocationDTO;

public class Buyer {
	private String buyerId;
    private String buyerName;
    private double offeredPricePerQtl;
    private LocationDTO location;
    private double minQtyQtl;
    private String type; // e.g. wholesaler, exporter, mandi
    
    public Buyer(String buyerId, String buyerName, double offeredPricePerQtl, LocationDTO location, double minQtyQtl, String type) {
        this.buyerId = buyerId;
        this.buyerName = buyerName;
        this.offeredPricePerQtl = offeredPricePerQtl;
        this.location = location;
        this.minQtyQtl = minQtyQtl;
        this.type = type;
    }

    public String getBuyerId() { return buyerId; }
    public String getBuyerName() { return buyerName; }
    public double getOfferedPricePerQtl() { return offeredPricePerQtl; }
    public LocationDTO getLocation() { return location; }
    public double getMinQtyQtl() { return minQtyQtl; }
    public String getType() { return type; }

}
