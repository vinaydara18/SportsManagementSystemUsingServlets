package com.codegnan.dto;

public class Player {

    private int pid;
    private String pname;
    private String sport;
    private String team;

    public Player() {
        super();
    }

    public Player(int pid, String pname, String sport, String team) {
        super();
        this.pid = pid;
        this.pname = pname;
        this.sport = sport;
        this.team = team;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }
}
