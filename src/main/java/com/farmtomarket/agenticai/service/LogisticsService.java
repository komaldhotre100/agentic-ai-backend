package com.farmtomarket.agenticai.service;

import com.farmtomarket.agenticai.dto.LocationDTO;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class LogisticsService {
	
	@Value("${logistics.api.url}")
	private String logisticsApiUrl;
	
	@Value("${logistics.api.key}")
	private String logisticsApiKey;
	

	private final RestTemplate restTemplate = new RestTemplate();
    private final String apiKey = logisticsApiKey; 

    /**
     * Compute driving distance (in km) between two coordinates using OpenRouteService
     * Fallback: straight-line distance if ORS can't route
     */
    public double computeDistanceKm(LocationDTO origin, LocationDTO destination) {
        try {
            
            String url = logisticsApiUrl + logisticsApiKey + "&start=" + origin.getLon() + "," + origin.getLat() + "&end=" + destination.getLon() + "," + destination.getLat();

            
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            
            if (response != null && response.containsKey("routes")) {
                List<Map<String, Object>> routes = (List<Map<String, Object>>) response.get("routes");
                if (!routes.isEmpty()) {
                    Map<String, Object> summary = (Map<String, Object>) routes.get(0).get("summary");
                    double distanceMeters = Double.parseDouble(summary.get("distance").toString());
                    return distanceMeters / 1000.0; // Convert meters to km
                }
            }
        } catch (HttpClientErrorException.NotFound e) {
            // ORS couldn't route -> fallback to straight-line distance
            return computeStraightLineDistance(origin, destination);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return computeStraightLineDistance(origin, destination); // fallback
    }

    /**
     * Estimate cost per quintal given distance and quantity
     */
    public double estimateCostPerQtl(double distanceKm, double qtyQtl) {
        double costPerKmPerQtl = 5.0; // Example: ₹5 per km per quintal
        return distanceKm * costPerKmPerQtl;
    }

    /**
     * Straight-line (Haversine) distance as fallback
     */
    private double computeStraightLineDistance(LocationDTO origin, LocationDTO dest) {
        double R = 6371; // Earth radius in km
        double dLat = Math.toRadians(dest.getLat() - origin.getLat());
        double dLon = Math.toRadians(dest.getLon() - origin.getLon());
        double lat1 = Math.toRadians(origin.getLat());
        double lat2 = Math.toRadians(dest.getLat());

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.sin(dLon / 2) * Math.sin(dLon / 2) * Math.cos(lat1) * Math.cos(lat2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c; // distance in km
    }
    
}
