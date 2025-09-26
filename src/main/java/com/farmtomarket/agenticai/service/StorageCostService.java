package com.farmtomarket.agenticai.service;

import org.springframework.stereotype.Service;

@Service
public class StorageCostService {
	
	public double computeStorageImpact(double qtyQtl, double storageCostPerQtl, double predictedPrice, double currentPrice) {
        double profitIfStored = (predictedPrice - currentPrice - storageCostPerQtl) * qtyQtl;
        return Math.round(profitIfStored);
    }

}
