package com.kreedaankana.models;

public class Team {
    private String id;
    private String teamName;
    private String village;
    private String sport;
    private int wins;
    private int losses;

    public Team() {}

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }
    public int getWins() { return wins; }
    public void setWins(int wins) { this.wins = wins; }
    public int getLosses() { return losses; }
    public void setLosses(int losses) { this.losses = losses; }
}