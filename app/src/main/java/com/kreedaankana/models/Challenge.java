package com.kreedaankana.models;

import java.util.List;

public class Challenge {
    private String id;
    private String fromTeam;
    private String fromVillage;
    private String sport;
    private String message;
    private String preferredDate;
    private String preferredTime;
    private String status; // "open", "accepted", "closed"
    private long timestamp;
    private List<String> replies;
    private String userId;

    public Challenge() {}

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getFromTeam() { return fromTeam; }
    public void setFromTeam(String fromTeam) { this.fromTeam = fromTeam; }
    public String getFromVillage() { return fromVillage; }
    public void setFromVillage(String fromVillage) { this.fromVillage = fromVillage; }
    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getPreferredDate() { return preferredDate; }
    public void setPreferredDate(String preferredDate) { this.preferredDate = preferredDate; }
    public String getPreferredTime() { return preferredTime; }
    public void setPreferredTime(String preferredTime) { this.preferredTime = preferredTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    public List<String> getReplies() { return replies; }
    public void setReplies(List<String> replies) { this.replies = replies; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}