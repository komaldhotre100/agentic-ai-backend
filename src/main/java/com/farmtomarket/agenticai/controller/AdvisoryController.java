package com.farmtomarket.agenticai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farmtomarket.agenticai.dto.AdvisoryResponse;
import com.farmtomarket.agenticai.dto.AgentRequest;
import com.farmtomarket.agenticai.service.AdvisoryService;

@RestController
@RequestMapping("/api/advisory")
public class AdvisoryController {

	private final AdvisoryService advisoryService;

    public AdvisoryController(AdvisoryService advisoryService) {
        this.advisoryService = advisoryService;
    }

    @PostMapping("/generate")
    public ResponseEntity<AdvisoryResponse> generate(@RequestBody AgentRequest req) {
        AdvisoryResponse response = advisoryService.generateAdvisory(req);
        return ResponseEntity.ok(response);
    }
}
