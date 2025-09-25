package com.farmtomarket.agenticai.tool;

import com.farmtomarket.agenticai.dto.AgentRequest;
import com.farmtomarket.agenticai.dto.TraceEntry;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class LLMClient {
	
    public List<TraceEntry> createReasoningTrace(AgentRequest req, double marketAvg) {
        List<TraceEntry> trace = new ArrayList<>();
        trace.add(new TraceEntry("plan", "Planned to check market price, buyer directory, logistics."));
        trace.add(new TraceEntry("marketPrice", "Average market price for " + req.getCrop() + " in " +
                (req.getLocation() != null ? req.getLocation().getCity() : "region") + " is ₹" + marketAvg + "/qtl."));
        trace.add(new TraceEntry("decision", "Ranked buyers by estimated net profit and feasibility."));
        return trace;
    }

}
