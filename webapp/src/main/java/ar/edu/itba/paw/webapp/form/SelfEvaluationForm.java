package ar.edu.itba.paw.webapp.form;

import org.hibernate.validator.constraints.Range;

import javax.validation.constraints.NotNull;

public class SelfEvaluationForm {

    @Range(min = 1, max = 5)
    @NotNull
    private Integer performanceScore;

    @Range(min = 1, max = 5)
    @NotNull
    private Integer focusScore;

    @Range(min = 1, max = 5)
    @NotNull
    private Integer communicationScore;

    @Range(min = 1, max = 5)
    @NotNull
    private Integer initiativeScore;

    @Range(min = 1, max = 5)
    @NotNull
    private Integer learningScore;

    @Range(min = 1, max = 10)
    @NotNull
    private Integer climateScore;

    public Integer getPerformanceScore() {
        return performanceScore;
    }

    public void setPerformanceScore(Integer performanceScore) {
        this.performanceScore = performanceScore;
    }

    public Integer getFocusScore() {
        return focusScore;
    }

    public void setFocusScore(Integer focusScore) {
        this.focusScore = focusScore;
    }

    public Integer getCommunicationScore() {
        return communicationScore;
    }

    public void setCommunicationScore(Integer communicationScore) {
        this.communicationScore = communicationScore;
    }

    public Integer getInitiativeScore() {
        return initiativeScore;
    }

    public void setInitiativeScore(Integer initiativeScore) {
        this.initiativeScore = initiativeScore;
    }

    public Integer getLearningScore() {
        return learningScore;
    }

    public void setLearningScore(Integer learningScore) {
        this.learningScore = learningScore;
    }

    public Integer getClimateScore() {
        return climateScore;
    }

    public void setClimateScore(Integer climateScore) {
        this.climateScore = climateScore;
    }
}
