package com.farmtomarket.agenticai.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

@Service
public class MarketPriceService {
	
	@Value("${market.rapid.api.key}")
	private String marketRapidApiKey;
	
	@Value("${market.rapid.api.host}")
	private String marketRapidApiHost;


	private final RestTemplate restTemplate = new RestTemplate();
    private final String rapidApiKey = marketRapidApiKey ; 
    private final String rapidApiHost = marketRapidApiHost; 
    /**
     * Get current crop price using Commodity Price API by API-Ninjas
     */
    public double getAvgPricePerQtl(String crop) {
        if (crop == null || crop.isEmpty()) return 1000;

        try {
            
        	String url = "https://" + marketRapidApiHost + "/v1/commodityprice?name=" + crop;
        	

            HttpHeaders headers = new HttpHeaders();
            headers.set("X-RapidAPI-Key", marketRapidApiKey);
            headers.set("X-RapidAPI-Host", marketRapidApiHost);

            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<Map> response = restTemplate.exchange(
                    url,
                    org.springframework.http.HttpMethod.GET,
                    entity,
                    Map.class
            );

            Map body = response.getBody();

            if (body != null && body.containsKey("price")) {
                double pricePerUnit = Double.parseDouble(body.get("price").toString());
                // Example: convert to per quintal (100kg) if needed
                return pricePerUnit * 100;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 1000; // fallback
    }

}
