package com.farmtomarket.agenticai.service;

import com.farmtomarket.agenticai.dto.LocationDTO;
import com.farmtomarket.agenticai.model.Buyer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BuyerDirectoryService {
	
	// Return a mock list of buyers near the given location.
    public List<Buyer> findBuyers(String crop, LocationDTO farmerLocation, double qtyQtl) {
        List<Buyer> list = new ArrayList<>();

        // Buyer 1: local mandi
        LocationDTO loc1 = new LocationDTO();
        loc1.setCity(farmerLocation.getCity());
        loc1.setLat(farmerLocation.getLat() + 0.03);
        loc1.setLon(farmerLocation.getLon() + 0.02);
        list.add(new Buyer("B1", "Local Mandi Pune", 2300.0, loc1, 1, "mandi"));

        // Buyer 2: wholesaler
        LocationDTO loc2 = new LocationDTO();
        loc2.setCity(farmerLocation.getCity());
        loc2.setLat(farmerLocation.getLat() + 0.02);
        loc2.setLon(farmerLocation.getLon() - 0.01);
        list.add(new Buyer("B2", "Pune Fresh Wholesalers", 2400.0, loc2, 5, "wholesaler"));
        
     // Buyer 3: exporter (higher price, higher min qty)
        LocationDTO loc3 = new LocationDTO();
        loc3.setCity("Mumbai");
        loc3.setLat(farmerLocation.getLat() - 1.5);
        loc3.setLon(farmerLocation.getLon() - 2.0);
        list.add(new Buyer("B3", "ExporterX", 2700.0, loc3, 50, "exporter"));

        return list;
    }

}
