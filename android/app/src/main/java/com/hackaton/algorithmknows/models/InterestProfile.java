package com.hackaton.algorithmknows.models;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class InterestProfile implements Serializable {
    private String primaryInterest;
    private List<String> secondaryInterests;
    private List<String> latentInterests;
    private String learningIntent;
    private String careerIntent;
    private List<String> evidence;
    private double confidence;
    private Map<String, Integer> domainMatchScores;

    public InterestProfile() {}

    public InterestProfile(String primaryInterest, List<String> secondaryInterests, List<String> latentInterests,
                           String learningIntent, String careerIntent, List<String> evidence,
                           double confidence, Map<String, Integer> domainMatchScores) {
        this.primaryInterest = primaryInterest;
        this.secondaryInterests = secondaryInterests;
        this.latentInterests = latentInterests;
        this.learningIntent = learningIntent;
        this.careerIntent = careerIntent;
        this.evidence = evidence;
        this.confidence = confidence;
        this.domainMatchScores = domainMatchScores;
    }

    public String getPrimaryInterest() { return primaryInterest; }
    public void setPrimaryInterest(String primaryInterest) { this.primaryInterest = primaryInterest; }

    public List<String> getSecondaryInterests() { return secondaryInterests; }
    public void setSecondaryInterests(List<String> secondaryInterests) { this.secondaryInterests = secondaryInterests; }

    public List<String> getLatentInterests() { return latentInterests; }
    public void setLatentInterests(List<String> latentInterests) { this.latentInterests = latentInterests; }

    public String getLearningIntent() { return learningIntent; }
    public void setLearningIntent(String learningIntent) { this.learningIntent = learningIntent; }

    public String getCareerIntent() { return careerIntent; }
    public void setCareerIntent(String careerIntent) { this.careerIntent = careerIntent; }

    public List<String> getEvidence() { return evidence; }
    public void setEvidence(List<String> evidence) { this.evidence = evidence; }

    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }

    public Map<String, Integer> getDomainMatchScores() { return domainMatchScores; }
    public void setDomainMatchScores(Map<String, Integer> domainMatchScores) { this.domainMatchScores = domainMatchScores; }
}
