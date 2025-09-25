package com.farmtomarket.agenticai.dto;

import java.util.List;
public class AgentResponse {
	private List<BuyerOption> options;
    private List<TraceEntry> reasoningTrace;

    public List<BuyerOption> getOptions() { return options; }
    public void setOptions(List<BuyerOption> options) { this.options = options; }

    public List<TraceEntry> getReasoningTrace() { return reasoningTrace; }
    public void setReasoningTrace(List<TraceEntry> reasoningTrace) { this.reasoningTrace = reasoningTrace; }

}
