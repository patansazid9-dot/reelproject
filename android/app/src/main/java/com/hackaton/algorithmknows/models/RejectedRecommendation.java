package com.hackaton.algorithmknows.models;

import java.io.Serializable;

public class RejectedRecommendation implements Serializable {
    private InteractionItem item;
    private int hypeScore;
    private int qualityScore;
    private String rejectionReason;

    public RejectedRecommendation() {}

    public RejectedRecommendation(InteractionItem item, int hypeScore, int qualityScore, String rejectionReason) {
        this.item = item;
        this.hypeScore = hypeScore;
        this.qualityScore = qualityScore;
        this.rejectionReason = rejectionReason;
    }

    public InteractionItem getItem() { return item; }
    public void setItem(InteractionItem item) { this.item = item; }

    public int getHypeScore() { return hypeScore; }
    public void setHypeScore(int hypeScore) { this.hypeScore = hypeScore; }

    public int getQualityScore() { return qualityScore; }
    public void setQualityScore(int qualityScore) { this.qualityScore = qualityScore; }

    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
}
