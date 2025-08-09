package model;

public class Player {
    private int id;
    private String name;
    private String team;
    private int runs;

    public Player(int id, String name, String team, int runs) {
        this.id = id;
        this.name = name;
        this.team = team;
        this.runs = runs;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", team='" + team + '\'' +
                ", runs=" + runs +
                '}';
    }
}
