package com.farmtomarket.agenticai.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.farmtomarket.agenticai.model.Farmer;
import com.farmtomarket.agenticai.model.FarmerPreference;
import com.farmtomarket.agenticai.repository.FarmerPreferenceRepository;
import com.farmtomarket.agenticai.repository.FarmerRepository;

@Service
public class KnowledgeBaseService {
	
	@Autowired
    private FarmerRepository farmerRepository;

    public Farmer saveFarmerIfNotExists(String farmerId, String name) {
        // Find by farmerId (custom field)
        Optional<Farmer> optionalFarmer = farmerRepository.findByFarmerId(farmerId);
        if (optionalFarmer.isPresent()) {
            return optionalFarmer.get();
        }

        // Save new farmer if not exists
        Farmer newFarmer = new Farmer();
        newFarmer.setFarmerId(farmerId);
        newFarmer.setName(name);
        return farmerRepository.save(newFarmer);
    }
	

}
