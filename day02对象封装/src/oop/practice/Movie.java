package oop.practice;

public class Movie {
    private int id;
    private String name;
    private double rate;
    private String wantWatch;
    private String leader;
    private String[] actors;
    private String label;

    public Movie() {
    }

    public Movie(int id, String name, double rate, String wantWatch, String leader, String[] actors, String label) {
        this.id = id;
        this.name = name;
        this.rate = rate;
        this.wantWatch = wantWatch;
        this.leader = leader;
        this.actors = actors;
        this.label = label;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getWantWatch() {
        return wantWatch;
    }

    public void setWantWatch(String wantWatch) {
        this.wantWatch = wantWatch;
    }

    public String getLeader() {
        return leader;
    }

    public void setLeader(String leader) {
        this.leader = leader;
    }

    public String[] getActors() {
        return actors;
    }

    public void setActors(String[] actors) {
        this.actors = actors;
    }

}
