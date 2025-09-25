package com.farmtomarket.agenticai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;
import java.util.*;
@Service
public class WeatherService {
	
	@Value("${weather.api.key}")
	private String weatherApiKey;
	
	@Value("${weather.api.url}")
    private String weatherApiUrl;
	
	
	private final RestTemplate restTemplate = new RestTemplate();
	private final String apiKey = weatherApiKey; 

	public String checkWeatherRisk(double lat, double lon) {
	    
		String url = weatherApiUrl + lat + "&lon=" + lon + "&appid=" + weatherApiKey;
	    
	    Map<String, Object> response = restTemplate.getForObject(url, Map.class);
	    if (response != null) {
	        List<Map<String, Object>> weatherList = (List<Map<String, Object>>) response.get("weather");
	        if (!weatherList.isEmpty()) {
	            String description = (String) weatherList.get(0).get("description");
	            if (description.contains("rain") || description.contains("storm")) {
	                return "High risk";
	            }
	            return "Low risk (" + description + ")";
	        }
	    }
	    return "Low risk";
	}


}
