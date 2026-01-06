package ar.edu.itba.paw.models;

public class EvaluationStats {
    private Double performance;
    private Double focus;
    private Double communication;
    private Double initiative;
    private Double learning;
    private Double climate;
    private String teamName;
    private UserArea userArea;

    public EvaluationStats(Double performance, Double focus, Double communication, Double initiative, Double learning, Double climate) {
        this.performance = performance;
        this.focus = focus;
        this.communication = communication;
        this.initiative = initiative;
        this.learning = learning;
        this.climate = climate;
        this.teamName = null;
        this.userArea = null;
    }
    public EvaluationStats(Double performance, Double focus, Double communication, Double initiative, Double learning, Double climate, String teamName) {
        this(performance, focus, communication, initiative, learning, climate);
        this.teamName = teamName;
        this.userArea = null;
    }
    public EvaluationStats(Double performance, Double focus, Double communication, Double initiative, Double learning, Double climate, UserArea userArea) {
        this(performance, focus, communication, initiative, learning, climate);
        this.userArea = userArea;
        this.teamName = null;
    }

    public Double getPerformance() {
        return performance;
    }

    public Double getFocus() {
        return focus;
    }

    public Double getCommunication() {
        return communication;
    }

    public Double getInitiative() {
        return initiative;
    }

    public Double getLearning() {
        return learning;
    }

    public Double getClimate() {
        return climate;
    }

    public String getTeamName() {
        return teamName;
    }

    public UserArea getUserArea() {
        return userArea;
    }

    public void setPerformance(Double performance) {
        this.performance = performance;
    }

    public void setFocus(Double focus) {
        this.focus = focus;
    }

    public void setCommunication(Double communication) {
        this.communication = communication;
    }

    public void setInitiative(Double initiative) {
        this.initiative = initiative;
    }

    public void setLearning(Double learning) {
        this.learning = learning;
    }

    public void setClimate(Double climate) {
        this.climate = climate;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public void setUserArea(UserArea userArea) {
        this.userArea = userArea;
    }
}
