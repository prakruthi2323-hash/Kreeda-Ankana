package com.kreedaankana.models;

public class Booking {
    private String id;
    private String teamName;
    private String village;
    private String sport;
    private String date;
    private String timeSlot;
    private String userId;

    public Booking() {}

    public Booking(String teamName, String village, String sport,
                   String date, String timeSlot, String userId) {
        this.teamName = teamName;
        this.village = village;
        this.sport = sport;
        this.date = date;
        this.timeSlot = timeSlot;
        this.userId = userId;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}