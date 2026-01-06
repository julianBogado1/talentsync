package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Entity(name = "SelfEvaluation")
@Table(name= "self_evaluations")
public class SelfEvaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "evaluation_id_seq")
    @SequenceGenerator(sequenceName = "evaluation_id_seq", name = "evaluation_id_seq", allocationSize = 1)
    @Column(name = "evaluation_id")
    private Long evaluationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "performance")
    private Integer performanceScore;

    @Column(name = "focus")
    private Integer focusScore;

    @Column(name = "communication")
    private Integer communicationScore;

    @Column(name = "initiative")
    private Integer initiativeScore;

    @Column(name = "learning")
    private Integer learningScore;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "climate")
    private Integer climateScore;

    public SelfEvaluation(User user, Integer performanceScore, Integer focusScore, Integer communicationScore, Integer initiativeScore, Integer learningScore, Integer climateScore) {
        this.user = user;
        this.performanceScore = performanceScore;
        this.focusScore = focusScore;
        this.communicationScore = communicationScore;
        this.initiativeScore = initiativeScore;
        this.learningScore = learningScore;
        this.createdAt = LocalDateTime.now();
        this.climateScore = climateScore;
    }

    public SelfEvaluation() {
        // For Hibernate
    }

    public Long getEvaluationId() {
        return evaluationId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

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
    public String getCreatedAtAsDate() {
        return this.createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getClimateScore() {
        return climateScore;
    }

    public void setClimateScore(Integer climateScore) {
        this.climateScore = climateScore;
    }

}
