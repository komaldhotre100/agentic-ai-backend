package com.farmtomarket.agenticai.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class PriceService {
	
    private static final Map<String, Double> priceData = new HashMap<>();

    static {
        priceData.put("Tomato", 2200.0);
        priceData.put("Wheat", 2100.0);
        priceData.put("Rice", 2400.0);
        priceData.put("Potato", 1800.0);
        priceData.put("Soybean", 4000.0);
        priceData.put("palladium",8900.0);
    }

    public double getCurrentPrice(String crop, String city) {
        return priceData.getOrDefault(crop, 2000.0); // fallback price
    }

}
