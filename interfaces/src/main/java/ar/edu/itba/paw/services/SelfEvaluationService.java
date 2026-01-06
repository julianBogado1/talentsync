package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.EvaluationStats;
import ar.edu.itba.paw.models.SelfEvaluation;
import ar.edu.itba.paw.models.User;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface SelfEvaluationService {

    /**
     * Creates a new SelfEvaluation
     * @param user
     * @param performanceScore
     * @param focusScore
     * @param communicationScore
     * @param initiativeScore
     * @param learningScore
     * @param climateScore
     * @return an Optional containing the SelfEvaluation, or an empty Optional if wasn´t created.
     */
    Optional<SelfEvaluation> create(User user, Integer performanceScore, Integer focusScore, Integer communicationScore, Integer initiativeScore, Integer learningScore, Integer climateScore);

    /**
     * Finds a self evaluation by its id
     * @param evaluationId
     * @return an Optional containing the SelfEvaluation, or an empty Optional if wasn´t found.
     */
    Optional<SelfEvaluation> findByEvaluationId(Integer evaluationId);

    /**
     * Finds self evaluations by a given user id
     * @param userId
     * @param page
     * @param size
     * @return List of SelfEvaluations made by a given user id
     */
    List<SelfEvaluation> getEvaluationsByUserId(Integer userId, int page, int size);

    /**
     * Get evaluations by enterprise id
     * @param enterpriseId
     * @param page
     * @param size
     * @return List of SelfEvaluations of a given enterprise id
     */
    List<SelfEvaluation> getEvaluationsByEnterpriseId(Long enterpriseId, int page, int size);

    /**
     * Amount of self evaluations made by a given user id
     * @param userId
     * @return Number of self evaluations done by a user id
     */
    Integer getEvaluationCountByUserId(Integer userId);

    /**
     * Amount of self evaluations related to an enterprise id
     * @param enterpriseId
     * @return Number of self evaluations related to an enterprise id
     */
    Integer getEvaluationCountByEnterpriseId(Long enterpriseId);

    /**
     * Get average performance score for a given enterprise considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The average performance score.
     */
    Double getAveragePerformanceScoreByEnterpriseIdAllTime(Long enterpriseId);

    /**
     * Get average focus score for a given enterprise considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The average focus score.
     */
    Double getAverageFocusScoreByEnterpriseIdAllTime(Long enterpriseId);

    /**
     * Get average communication score for a given enterprise considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The average communication score.
     */
    Double getAverageCommunicationScoreByEnterpriseIdAllTime(Long enterpriseId);

    /**
     * Get average initiative score for a given enterprise considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The average initiative score.
     */
    Double getAverageInitiativeScoreByEnterpriseIdAllTime(Long enterpriseId);

    /**
     * Get average learning score for a given enterprise considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The average learning score.
     */
    Double getAverageLearningScoreByEnterpriseIdAllTime(Long enterpriseId);

    /**
     * Get average performance score for a given enterprise within a specific date range.
     * @param enterpriseId The ID of the enterprise.
     * @param from Start date of the range (inclusive).
     * @param to End date of the range (inclusive).
     * @return The average performance score within the date range.
     */
    Double getAveragePerformanceScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to);

    /**
     * Get average focus score for a given enterprise within a specific date range.
     * @param enterpriseId The ID of the enterprise.
     * @param from Start date of the range (inclusive).
     * @param to End date of the range (inclusive).
     * @return The average focus score within the date range.
     */
    Double getAverageFocusScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to);

    /**
     * Get average communication score for a given enterprise within a specific date range.
     * @param enterpriseId The ID of the enterprise.
     * @param from Start date of the range (inclusive).
     * @param to End date of the range (inclusive).
     * @return The average communication score within the date range.
     */
    Double getAverageCommunicationScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to);

    /**
     * Get average initiative score for a given enterprise within a specific date range.
     * @param enterpriseId The ID of the enterprise.
     * @param from Start date of the range (inclusive).
     * @param to End date of the range (inclusive).
     * @return The average initiative score within the date range.
     */
    Double getAverageInitiativeScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to);

    /**
     * Get average learning score for a given enterprise within a specific date range.
     * @param enterpriseId The ID of the enterprise.
     * @param from Start date of the range (inclusive).
     * @param to End date of the range (inclusive).
     * @return The average learning score within the date range.
     */
    Double getAverageLearningScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to);

    /**
     * Get average climate score for a given enterprise considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The average climate score.
     */
    Double getAverageClimateScoreByEnterpriseId(Long enterpriseId);


    /**
     * Get average evaluations by enterprise considering all time.
     *
     * @param enterpriseId The ID of the enterprise.
     * @param page         Page number for pagination.
     * @param size         Number of evaluations per page.
     * @return List of EvaluationStats containing average scores.
     */
    EvaluationStats getAvgByEnterpriseAllTime(Long enterpriseId, int page, int size);

    /**
     * Get average evaluations by team considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @param page Page number for pagination.
     * @param size Number of evaluations per page.
     * @return List of EvaluationStats containing average scores for each team.
     */
    List<EvaluationStats> getAvgByTeamAllTime(Long enterpriseId, int page, int size);

    /**
     * Get average evaluations by area considering all time.
     * @param enterpriseId The ID of the enterprise.
     * @param page Page number for pagination.
     * @param size Number of evaluations per page.
     * @return List of EvaluationStats containing average scores for each area.
     */
    List<EvaluationStats> getAvgByAreaAllTime(Long enterpriseId, int page, int size);

    /**
     * Get the total count of evaluations by team for all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The total count of evaluations by team for all time.
     */
    Long getAvgByTeamAllTimeCount(Long enterpriseId);

    /**
     * Get the total count of evaluations by area for all time.
     * @param enterpriseId The ID of the enterprise.
     * @return The total count of evaluations by area for all time.
     */
    Long getAvgByAreaAllTimeCount(Long enterpriseId);
}
