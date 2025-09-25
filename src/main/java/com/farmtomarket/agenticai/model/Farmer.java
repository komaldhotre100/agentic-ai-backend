package com.farmtomarket.agenticai.model;

import javax.persistence.*;
import java.util.*;

@Entity
@Table(name = "farmers")
public class Farmer {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "farmer_id", unique = true, nullable = false)
    private String farmerId;

    @Column(name = "name")
    private String name;
    
    @OneToMany(mappedBy = "farmer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<FarmerPreference> preferences = new HashSet<>();

 // Default constructor (required by JPA)
    public Farmer() {}

    // All-args constructor
    public Farmer(String farmerId, String name) {
        this.farmerId = farmerId;
        this.name = name;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFarmerId() { return farmerId; }
    public void setFarmerId(String farmerId) { this.farmerId = farmerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Set<FarmerPreference> getPreferences() { return preferences; }
    public void setPreferences(Set<FarmerPreference> preferences) { this.preferences = preferences; }

}
