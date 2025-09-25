package com.farmtomarket.agenticai.controller;

import com.farmtomarket.agenticai.dto.AgentRequest;
import com.farmtomarket.agenticai.dto.AgentResponse;
import com.farmtomarket.agenticai.service.AgentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agent")
public class AgentController {
	
	private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    // Main endpoint used by the React front-end
    @PostMapping("/query")
    public ResponseEntity<AgentResponse> query(@RequestBody AgentRequest request) {
        AgentResponse resp = agentService.handleQuery(request);
        return ResponseEntity.ok(resp);
    }

}
