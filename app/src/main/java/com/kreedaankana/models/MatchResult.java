package com.kreedaankana.models;

public class MatchResult {
    private String id;
    private String team1;
    private String team2;
    private String score1;
    private String score2;
    private String winner;
    private String sport;
    private String date;
    private String postedBy;
    private long timestamp;

    public MatchResult() {}

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTeam1() { return team1; }
    public void setTeam1(String team1) { this.team1 = team1; }
    public String getTeam2() { return team2; }
    public void setTeam2(String team2) { this.team2 = team2; }
    public String getScore1() { return score1; }
    public void setScore1(String score1) { this.score1 = score1; }
    public String getScore2() { return score2; }
    public void setScore2(String score2) { this.score2 = score2; }
    public String getWinner() { return winner; }
    public void setWinner(String winner) { this.winner = winner; }
    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getPostedBy() { return postedBy; }
    public void setPostedBy(String postedBy) { this.postedBy = postedBy; }
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}