package com.farmtomarket.agenticai.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "farmer_preferences")
public class FarmerPreference {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
    //@JoinColumn(name = "farmer_id") 
	@JoinColumn(name = "farmer_id", nullable = false)
    private Farmer farmer;
    
	
	@Column(nullable = false)
    private String crop;
	
	@Column(nullable = false)
    private String buyerId;
	
	@Column(name = "last_used", nullable = false)
	private LocalDateTime lastUsed = LocalDateTime.now();
	
	public LocalDateTime getLastUsed() {
		return lastUsed;
	}

	public void setLastUsed(LocalDateTime lastUsed) {
		this.lastUsed = lastUsed;
	}

	// Default constructor (required by JPA)
    public FarmerPreference() {}

    
    public FarmerPreference(Farmer farmer, String crop, String buyerId) {
        this.farmer = farmer;
        this.crop = crop;
        this.buyerId = buyerId;
        this.lastUsed = LocalDateTime.now();
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCrop() { return crop; }
    public void setCrop(String crop) { this.crop = crop; }
    public String getBuyerId() { return buyerId; }
    public void setBuyerId(String buyerId) { this.buyerId = buyerId; }
    

}
