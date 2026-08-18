package com.hackaton.algorithmknows.models;

import java.io.Serializable;
import java.util.List;

public class InteractionItem implements Serializable {
    private String id;
    private String title;
    private String creator;
    private String caption;
    private String transcript;
    private String category;
    private List<String> topics;
    private int duration;
    private double watchPercentage;
    private boolean liked;
    private boolean saved;
    private boolean shared;
    private int replayCount;
    private double engagementScore;
    private double qualityScore;
    private double hypeScore;
    private int videoResId;
    private String videoUrl;

    public InteractionItem() {}

    public InteractionItem(String id, String title, String creator, String caption, String transcript,
                           String category, List<String> topics, int duration, double watchPercentage,
                           boolean liked, boolean saved, boolean shared, int replayCount,
                           double engagementScore, double qualityScore, double hypeScore,
                           int videoResId, String videoUrl) {
        this.id = id;
        this.title = title;
        this.creator = creator;
        this.caption = caption;
        this.transcript = transcript;
        this.category = category;
        this.topics = topics;
        this.duration = duration;
        this.watchPercentage = watchPercentage;
        this.liked = liked;
        this.saved = saved;
        this.shared = shared;
        this.replayCount = replayCount;
        this.engagementScore = engagementScore;
        this.qualityScore = qualityScore;
        this.hypeScore = hypeScore;
        this.videoResId = videoResId;
        this.videoUrl = videoUrl;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCreator() { return creator; }
    public void setCreator(String creator) { this.creator = creator; }

    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }

    public String getTranscript() { return transcript; }
    public void setTranscript(String transcript) { this.transcript = transcript; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public List<String> getTopics() { return topics; }
    public void setTopics(List<String> topics) { this.topics = topics; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getWatchPercentage() { return watchPercentage; }
    public void setWatchPercentage(double watchPercentage) { this.watchPercentage = watchPercentage; }

    public boolean isLiked() { return liked; }
    public void setLiked(boolean liked) { this.liked = liked; }

    public boolean isSaved() { return saved; }
    public void setSaved(boolean saved) { this.saved = saved; }

    public boolean isShared() { return shared; }
    public void setShared(boolean shared) { this.shared = shared; }

    public int getReplayCount() { return replayCount; }
    public void setReplayCount(int replayCount) { this.replayCount = replayCount; }

    public double getEngagementScore() { return engagementScore; }
    public void setEngagementScore(double engagementScore) { this.engagementScore = engagementScore; }

    public double getQualityScore() { return qualityScore; }
    public void setQualityScore(double qualityScore) { this.qualityScore = qualityScore; }

    public double getHypeScore() { return hypeScore; }
    public void setHypeScore(double hypeScore) { this.hypeScore = hypeScore; }

    public int getVideoResId() { return videoResId; }
    public void setVideoResId(int videoResId) { this.videoResId = videoResId; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
}
