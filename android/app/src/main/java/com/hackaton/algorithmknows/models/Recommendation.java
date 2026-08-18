package com.hackaton.algorithmknows.models;

import java.io.Serializable;

public class Recommendation implements Serializable {
    private String id;
    private InteractionItem recommendedItem;
    private String category;
    private String difficulty;
    private int matchScore;
    private int learningValue;
    private int qualityScore;
    private int hypeScore;
    private String whyThisRecommendation;

    public Recommendation() {}

    public Recommendation(String id, InteractionItem recommendedItem, String category, String difficulty,
                          int matchScore, int learningValue, int qualityScore, int hypeScore,
                          String whyThisRecommendation) {
        this.id = id;
        this.recommendedItem = recommendedItem;
        this.category = category;
        this.difficulty = difficulty;
        this.matchScore = matchScore;
        this.learningValue = learningValue;
        this.qualityScore = qualityScore;
        this.hypeScore = hypeScore;
        this.whyThisRecommendation = whyThisRecommendation;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public InteractionItem getRecommendedItem() { return recommendedItem; }
    public void setRecommendedItem(InteractionItem recommendedItem) { this.recommendedItem = recommendedItem; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public int getMatchScore() { return matchScore; }
    public void setMatchScore(int matchScore) { this.matchScore = matchScore; }

    public int getLearningValue() { return learningValue; }
    public void setLearningValue(int learningValue) { this.learningValue = learningValue; }

    public int getQualityScore() { return qualityScore; }
    public void setQualityScore(int qualityScore) { this.qualityScore = qualityScore; }

    public int getHypeScore() { return hypeScore; }
    public void setHypeScore(int hypeScore) { this.hypeScore = hypeScore; }

    public String getWhyThisRecommendation() { return whyThisRecommendation; }
    public void setWhyThisRecommendation(String whyThisRecommendation) { this.whyThisRecommendation = whyThisRecommendation; }
}
