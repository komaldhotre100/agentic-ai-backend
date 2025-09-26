package com.farmtomarket.agenticai.service;

import org.springframework.stereotype.Service;

@Service
public class PriceTrendService {
	
	public double predictPrice(String crop, int storageDays) {
        double basePrice = 1000; // fallback
        // simple : +1% per day of storage
        return basePrice * (1 + 0.01 * storageDays);
    }

}
