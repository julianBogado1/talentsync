package ar.edu.itba.paw.persistence;


import ar.edu.itba.paw.models.EvaluationStats;
import ar.edu.itba.paw.models.SelfEvaluation;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.UserArea;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Primary
@Repository
public class SelfEvaluationHibernateDao implements SelfEvaluationDao {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<SelfEvaluation> create(User user, Integer performanceScore, Integer focusScore, Integer communicationScore, Integer initiativeScore, Integer learningScore, Integer climateScore) {
        SelfEvaluation se = new SelfEvaluation(user, performanceScore, focusScore, communicationScore, initiativeScore, learningScore, climateScore);
        em.persist(se);
        return Optional.of(se);
    }

    @Override
    public Optional<SelfEvaluation> findByEvaluationId(Integer evaluationId) {
        return Optional.ofNullable(em.find(SelfEvaluation.class, evaluationId));
    }

    @Override
    public List<SelfEvaluation> getEvaluationsByUserId(Integer userId, int page, int size) {
        Query nativeQuery = em.createNativeQuery("SELECT em.evaluation_id FROM self_evaluations  em WHERE em.user.id = :userId");
        nativeQuery.setParameter("userId", userId);
        nativeQuery.setFirstResult(page);
        nativeQuery.setMaxResults(size);
        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());
        final TypedQuery<SelfEvaluation> query = em.createQuery("from SelfEvaluation where evaluationId IN :filteredIds", SelfEvaluation.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    @Override
    public List<SelfEvaluation> getEvaluationsByEnterpriseId(Long enterpriseId, int page, int size) {
        Query nativeQuery = em.createNativeQuery("SELECT se.evaluation_id FROM self_evaluations se JOIN users u ON se.user_id = u.user_id WHERE u.enterprise_id = :enterpriseId ORDER BY se.created_at DESC");
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setFirstResult(page);
        nativeQuery.setMaxResults(size);
        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());
        final TypedQuery<SelfEvaluation> query = em.createQuery("from SelfEvaluation where evaluationId IN :filteredIds", SelfEvaluation.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    @Override
    public Integer getEvaluationCountByUserId(Integer userId) {
        Query nativeQuery = em.createNativeQuery("SELECT se.evaluation_id FROM self_evaluations se JOIN users u ON se.user_id = u.user_id WHERE u.user_id = :userId");
        nativeQuery.setParameter("userId", userId);
        Integer integer = ((Number) nativeQuery.getSingleResult()).intValue();
        return integer == null ? 0 : integer;
    }

    @Override
    public Integer getEvaluationCountByEnterpriseId(Long enterpriseId) {
        Query nativeQuery = em.createNativeQuery("SELECT COUNT(se.evaluation_id) FROM self_evaluations se JOIN users u ON se.user_id = u.user_id WHERE u.enterprise_id = :enterpriseId");
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        Integer integer = ((Number) nativeQuery.getSingleResult()).intValue();
        return integer == null ? 0 : integer;
    }

    @Override
    public Double getAveragePerformanceScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return getAverageScore("performanceScore", enterpriseId, null, null);
    }

    @Override
    public Double getAverageFocusScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return getAverageScore("focusScore", enterpriseId, null, null);
    }

    @Override
    public Double getAverageCommunicationScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return getAverageScore("communicationScore", enterpriseId, null, null);
    }

    @Override
    public Double getAverageInitiativeScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return getAverageScore("initiativeScore", enterpriseId, null, null);
    }

    @Override
    public Double getAverageLearningScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return getAverageScore("learningScore", enterpriseId, null, null);
    }

    @Override
    public Double getAveragePerformanceScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return getAverageScore("performanceScore", enterpriseId, from, to);
    }

    @Override
    public Double getAverageFocusScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return getAverageScore("focusScore", enterpriseId, from, to);
    }

    @Override
    public Double getAverageCommunicationScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return getAverageScore("communicationScore", enterpriseId, from, to);
    }

    @Override
    public Double getAverageInitiativeScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return getAverageScore("initiativeScore", enterpriseId, from, to);
    }

    @Override
    public Double getAverageLearningScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return getAverageScore("learningScore", enterpriseId, from, to);
    }

    @Override
    public Double getAverageClimateScoreByEnterpriseId(Long enterpriseId) {
        return getAverageScore("climateScore", enterpriseId, null, null);
    }

    private Double getAverageScore(String scoreField, Long enterpriseId, Date from, Date to) {
        StringBuilder jpql = new StringBuilder("SELECT AVG(se.");
        jpql.append(scoreField).append(") FROM SelfEvaluation se ")
                .append("JOIN se.user u WHERE u.enterprise.id = :enterpriseId");

        if (from != null && to != null) {
            jpql.append(" AND se.createdAt BETWEEN :from AND :to");
        }

        TypedQuery<Double> query = em.createQuery(jpql.toString(), Double.class);
        query.setParameter("enterpriseId", enterpriseId);

        if (from != null && to != null) {
            query.setParameter("from", from);
            query.setParameter("to", to);
        }
        return Optional.ofNullable(query.getSingleResult()).orElse(0.0);
    }

    private final static String queryFormatter = """
        SELECT
            %s
        FROM 
            self_evaluations se 
            JOIN users u ON se.user_id = u.user_id 
            %s
        WHERE 
            u.enterprise_id = :enterpriseId 
            AND se.created_at BETWEEN :from AND :to 
        %s
        %s
        """;

    @Override
    public EvaluationStats getAvgByEnterpriseAllTime(Long enterpriseId) {
        String query = queryFormatter.formatted("""
        COALESCE(AVG(se.performance),0) as avg_performance,
        COALESCE(AVG(se.focus),0) as avg_focus,
        COALESCE(AVG(se.communication),0) as avg_communication,
        COALESCE(AVG(se.initiative),0) as avg_initiative,
        COALESCE(AVG(se.learning),0) as avg_learning,
        COALESCE(AVG(se.climate),0) as avg_climate
        """, "", "", "");
        Query nativeQuery = em.createNativeQuery(query)
        .setParameter("enterpriseId", enterpriseId)
        .setParameter("from", LocalDateTime.of(0, 1, 1, 0, 0)) // all time
        .setParameter("to", LocalDateTime.now());

        @SuppressWarnings("unchecked")
        List<EvaluationStats> statList = nativeQuery.getResultList()
        .stream().map(o -> {
            Object[] row = (Object[]) o;
            return new EvaluationStats(
                    ((Number) row[0]).doubleValue(),    // avg_performance
                    ((Number) row[1]).doubleValue(),    // avg_focus
                    ((Number) row[2]).doubleValue(),    // avg_communication
                    ((Number) row[3]).doubleValue(),    // avg_initiative
                    ((Number) row[4]).doubleValue(),    // avg_learning
                    ((Number) row[5]).doubleValue()    // avg_climate
            );
        }).toList();
        return statList.get(0);
    }

    @Override
    public List<EvaluationStats> getAvgByTeamAllTime(Long enterpriseId, int page, int size) {
        String query = queryFormatter.formatted("""
        AVG(se.performance) as avg_performance,
        AVG(se.focus) as avg_focus,
        AVG(se.communication) as avg_communication,
        AVG(se.initiative) as avg_initiative,
        AVG(se.learning) as avg_learning,
        AVG(se.climate) as avg_climate,
        t.team_name """,
        "JOIN team_participants tp ON u.user_id = tp.user_id JOIN teams t ON tp.team_id = t.team_id", "GROUP BY t.team_id", "LIMIT :limit OFFSET :offset");
        Query nativeQuery = em.createNativeQuery(query)
                .setParameter("limit", size)
                .setParameter("offset", page)
                .setParameter("enterpriseId", enterpriseId)
                .setParameter("from", LocalDateTime.of(0, 1, 1, 0, 0)) // all time
                .setParameter("to", LocalDateTime.now());

        @SuppressWarnings("unchecked")
        List<EvaluationStats> statList = nativeQuery.getResultList()
                .stream().map(o -> {
                    Object[] row = (Object[]) o;
                    return new EvaluationStats(
                            ((Number) row[0]).doubleValue(),    // avg_performance
                            ((Number) row[1]).doubleValue(),    // avg_focus
                            ((Number) row[2]).doubleValue(),    // avg_communication
                            ((Number) row[3]).doubleValue(),    // avg_initiative
                            ((Number) row[4]).doubleValue(),    // avg_learning
                            ((Number) row[5]).doubleValue(),    // avg_climate
                            (String) row[6]                     //team name
                    );
                }).toList();
        return statList;
    }

    @Override
    public Long getAvgByTeamAllTimeCount(Long enterpriseId) {
        String query = queryFormatter.formatted("COUNT(*)",
                "JOIN team_participants tp ON u.user_id = tp.user_id JOIN teams t ON tp.team_id = t.team_id", "GROUP BY t.team_id", "");
        Query nativeQuery = em.createNativeQuery(query)
                .setParameter("enterpriseId", enterpriseId)
                .setParameter("from", LocalDateTime.of(0, 1, 1, 0, 0)) // all time
                .setParameter("to", LocalDateTime.now());

        return ((Number)nativeQuery.getSingleResult()).longValue();

    }


    @Override
    public List<EvaluationStats> getAvgByAreaAllTime(Long enterpriseId, int page, int size) {
        String query = queryFormatter.formatted("""
        AVG(se.performance) as avg_performance,
        AVG(se.focus) as avg_focus,
        AVG(se.communication) as avg_communication,
        AVG(se.initiative) as avg_initiative,
        AVG(se.learning) as avg_learning,
        AVG(se.climate) as avg_climate,
        u.user_area""", "", "GROUP BY u.user_area", "LIMIT :limit OFFSET :offset");
        Query nativeQuery = em.createNativeQuery(query)
                .setParameter("limit", size)
                .setParameter("offset", page)
                .setParameter("enterpriseId", enterpriseId)
                .setParameter("from", LocalDateTime.of(0, 1, 1, 0, 0)) // all time
                .setParameter("to", LocalDateTime.now());

        @SuppressWarnings("unchecked")
        List<EvaluationStats> statList = nativeQuery.getResultList()
                .stream().map(o -> {
                    Object[] row = (Object[]) o;
                    return new EvaluationStats(
                            ((Number) row[0]).doubleValue(),                // avg_performance
                            ((Number) row[1]).doubleValue(),                // avg_focus
                            ((Number) row[2]).doubleValue(),                // avg_communication
                            ((Number) row[3]).doubleValue(),                // avg_initiative
                            ((Number) row[4]).doubleValue(),                // avg_learning
                            ((Number) row[5]).doubleValue(),                // avg_climate
                            UserArea.fromCode(((Number)row[6]).intValue())  // user area
                    );
                }).toList();
        return statList;
    }

    @Override
    public Long getAvgByAreaAllTimeCount(Long enterpriseId) {
        String query = queryFormatter.formatted("COUNT(*)", "", "GROUP BY u.user_area", "");
        Query nativeQuery = em.createNativeQuery(query)
                .setParameter("enterpriseId", enterpriseId)
                .setParameter("from", LocalDateTime.of(0, 1, 1, 0, 0)) // all time
                .setParameter("to", LocalDateTime.now());

        return ((Number)nativeQuery.getSingleResult()).longValue();
    }

}
