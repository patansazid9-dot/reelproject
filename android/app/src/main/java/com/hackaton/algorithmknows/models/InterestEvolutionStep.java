package com.hackaton.algorithmknows.models;

import java.io.Serializable;
import java.util.List;

public class InterestEvolutionStep implements Serializable {
    private String day;
    private String label;
    private List<String> activeInterests;
    private String primaryDomain;
    private String keyTrigger;

    public InterestEvolutionStep() {}

    public InterestEvolutionStep(String day, String label, List<String> activeInterests, String primaryDomain, String keyTrigger) {
        this.day = day;
        this.label = label;
        this.activeInterests = activeInterests;
        this.primaryDomain = primaryDomain;
        this.keyTrigger = keyTrigger;
    }

    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public List<String> getActiveInterests() { return activeInterests; }
    public void setActiveInterests(List<String> activeInterests) { this.activeInterests = activeInterests; }

    public String getPrimaryDomain() { return primaryDomain; }
    public void setPrimaryDomain(String primaryDomain) { this.primaryDomain = primaryDomain; }

    public String getKeyTrigger() { return keyTrigger; }
    public void setKeyTrigger(String keyTrigger) { this.keyTrigger = keyTrigger; }
}
