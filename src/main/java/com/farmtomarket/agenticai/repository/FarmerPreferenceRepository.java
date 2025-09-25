package com.farmtomarket.agenticai.repository;

import com.farmtomarket.agenticai.model.Farmer;
import com.farmtomarket.agenticai.model.FarmerPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FarmerPreferenceRepository extends JpaRepository<FarmerPreference, Long> {
	
	// Query expecting farmer ID (Long), not Farmer object
    @Query("SELECT fp FROM FarmerPreference fp WHERE fp.farmer.id = :farmerId AND fp.crop = :crop")
    List<FarmerPreference> findByFarmerIdAndCrop(@Param("farmerId") Long farmerId, @Param("crop") String crop);

}
