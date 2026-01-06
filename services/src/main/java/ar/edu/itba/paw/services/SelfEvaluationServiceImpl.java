package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.EvaluationStats;
import ar.edu.itba.paw.models.SelfEvaluation;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.persistence.SelfEvaluationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class SelfEvaluationServiceImpl implements SelfEvaluationService {

    private final SelfEvaluationDao selfEvaluationDao;
    private final UserService userService;

    @Autowired
    public SelfEvaluationServiceImpl(SelfEvaluationDao selfEvaluationDao, UserService userService) {
        this.selfEvaluationDao = selfEvaluationDao;
        this.userService = userService;
    }

    @Override
    public Optional<SelfEvaluation> create(User user, Integer performanceScore, Integer focusScore, Integer communicationScore, Integer initiativeScore, Integer learningScore, Integer climateScore) {
        Optional<SelfEvaluation> selfEvaluation = selfEvaluationDao.create(user, performanceScore, focusScore, communicationScore, initiativeScore, learningScore, climateScore);
        userService.markEvaluationAsDone(user.getUserId());
        return selfEvaluation;
    }

    @Override
    public Optional<SelfEvaluation> findByEvaluationId(Integer evaluationId) {
        return selfEvaluationDao.findByEvaluationId(evaluationId);
    }

    @Override
    public List<SelfEvaluation> getEvaluationsByUserId(Integer userId, int page, int size) {
        return selfEvaluationDao.getEvaluationsByUserId(userId, page, size);
    }

    @Override
    public List<SelfEvaluation> getEvaluationsByEnterpriseId(Long enterpriseId, int page, int size) {
        return selfEvaluationDao.getEvaluationsByEnterpriseId(enterpriseId, page, size);
    }

    @Override
    public Integer getEvaluationCountByUserId(Integer userId) {
        return selfEvaluationDao.getEvaluationCountByUserId(userId);
    }

    @Override
    public Integer getEvaluationCountByEnterpriseId(Long enterpriseId) {
        return selfEvaluationDao.getEvaluationCountByEnterpriseId(enterpriseId);
    }

    @Override
    public Double getAveragePerformanceScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return selfEvaluationDao.getAveragePerformanceScoreByEnterpriseIdAllTime(enterpriseId);
    }

    @Override
    public Double getAverageFocusScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return selfEvaluationDao.getAverageFocusScoreByEnterpriseIdAllTime(enterpriseId);
    }

    @Override
    public Double getAverageCommunicationScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return selfEvaluationDao.getAverageCommunicationScoreByEnterpriseIdAllTime(enterpriseId);
    }

    @Override
    public Double getAverageInitiativeScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return selfEvaluationDao.getAverageInitiativeScoreByEnterpriseIdAllTime(enterpriseId);
    }

    @Override
    public Double getAverageLearningScoreByEnterpriseIdAllTime(Long enterpriseId) {
        return selfEvaluationDao.getAverageLearningScoreByEnterpriseIdAllTime(enterpriseId);
    }

    @Override
    public Double getAveragePerformanceScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return selfEvaluationDao.getAveragePerformanceScoreByEnterpriseIdWithRange(enterpriseId, from, to);
    }

    @Override
    public Double getAverageFocusScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return selfEvaluationDao.getAverageFocusScoreByEnterpriseIdWithRange(enterpriseId, from, to);
    }

    @Override
    public Double getAverageCommunicationScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return selfEvaluationDao.getAverageCommunicationScoreByEnterpriseIdWithRange(enterpriseId, from, to);
    }

    @Override
    public Double getAverageInitiativeScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return selfEvaluationDao.getAverageInitiativeScoreByEnterpriseIdWithRange(enterpriseId, from, to);
    }

    @Override
    public Double getAverageLearningScoreByEnterpriseIdWithRange(Long enterpriseId, Date from, Date to) {
        return selfEvaluationDao.getAverageLearningScoreByEnterpriseIdWithRange(enterpriseId, from, to);
    }

    @Override
    public Double getAverageClimateScoreByEnterpriseId(Long enterpriseId) {
        return selfEvaluationDao.getAverageClimateScoreByEnterpriseId(enterpriseId);
    }

    @Override
    public EvaluationStats getAvgByEnterpriseAllTime(Long enterpriseId, int page, int size) {
        return selfEvaluationDao.getAvgByEnterpriseAllTime(enterpriseId);
    }

    @Override
    public List<EvaluationStats> getAvgByTeamAllTime(Long enterpriseId, int page, int size) {
        return selfEvaluationDao.getAvgByTeamAllTime(enterpriseId, page, size);
    }

    @Override
    public List<EvaluationStats> getAvgByAreaAllTime(Long enterpriseId, int page, int size) {
        return selfEvaluationDao.getAvgByAreaAllTime(enterpriseId, page, size);
    }

    @Override
    public Long getAvgByTeamAllTimeCount(Long enterpriseId) {
        return selfEvaluationDao.getAvgByTeamAllTimeCount(enterpriseId);
    }

    @Override
    public Long getAvgByAreaAllTimeCount(Long enterpriseId) {
        return selfEvaluationDao.getAvgByAreaAllTimeCount(enterpriseId);
    }
}
