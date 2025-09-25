package com.farmtomarket.agenticai.repository;

import com.farmtomarket.agenticai.model.Farmer;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


//@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {

	Optional<Farmer> findByFarmerId(String farmerId);

}
