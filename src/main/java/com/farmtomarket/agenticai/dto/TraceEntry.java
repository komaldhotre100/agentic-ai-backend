package com.farmtomarket.agenticai.dto;

public class TraceEntry {
	private String step;
    private String text;

    public TraceEntry() {}
    public TraceEntry(String step, String text) { this.step = step; this.text = text; }

    public String getStep() { return step; }
    public void setStep(String step) { this.step = step; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

}
