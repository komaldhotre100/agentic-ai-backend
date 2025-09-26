package com.farmtomarket.agenticai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farmtomarket.agenticai.dto.AdvisoryResponse;
import com.farmtomarket.agenticai.dto.AgentRequest;
import com.farmtomarket.agenticai.service.FinanceService;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {
	
	private final FinanceService financeService;

    public FinanceController(FinanceService financeService) {
        this.financeService = financeService;
    }

    @PostMapping("/generate")
    public ResponseEntity<AdvisoryResponse> generate(@RequestBody AgentRequest req) {
        AdvisoryResponse response = financeService.generateFinancialAdvisory(req);
        return ResponseEntity.ok(response);
    }

}
