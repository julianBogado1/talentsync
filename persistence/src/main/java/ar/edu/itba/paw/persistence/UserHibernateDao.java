package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Primary
@Repository
public class UserHibernateDao implements UserDao {

    private final Logger LOGGER = LoggerFactory.getLogger(UserHibernateDao.class);

    @PersistenceContext
    private EntityManager em;

    // tested
    @Override
    public Optional<User> create(String username, String email, LocalDate birthday, String password, int vacLeft, int role, String languageTag, UserArea userArea, long enterpriseId) {
        Image image = em.getReference(Image.class, Defaults.getDefaultUserPhoto());
        Enterprise enterprise = em.getReference(Enterprise.class, enterpriseId);

        User user = new User(
                enterprise,
                username,
                email,
                password,
                vacLeft,
                0,
                role,
                false,
                image,
                birthday,
                null,
                null,
                languageTag,
                userArea
        );

        em.persist(user);
        return Optional.of(user);
    }

    // tested
    @Override
    public Optional<User> findById(long userId) {
        return Optional.ofNullable(em.find(User.class, userId));
    }

    // tested
    @Override
    public Optional<User> findByUsername(String username) {
        TypedQuery<User> query = em.createQuery(
                        "SELECT u FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username);

        return query.getResultList().stream().findFirst();
    }

    // tested
    @Override
    public Optional<User> findByEmail(String email) {
        TypedQuery<User> query = em.createQuery(
                        "SELECT u FROM User u WHERE u.userEmail = :email", User.class)
                .setParameter("email", email);

        return query.getResultList().stream().findFirst();
    }

    // tested
    @Override
    public List<User> findAllOnVacationUsers(long enterpriseId, int size, int page) {
        Query nativeQuery = em.createNativeQuery("SELECT u.user_id FROM users u WHERE user_enabled = TRUE AND u.user_state = :userState AND u.enterprise_id = :enterpriseId");
        nativeQuery.setParameter("userState", UserState.ON_VACATION.getCode());
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setFirstResult(page);
        nativeQuery.setMaxResults(size);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        if(filteredIds.isEmpty()){
            return List.of();
        }

        final TypedQuery<User> query = em.createQuery("from User where id IN :filteredIds",User.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    // tested
    @Override
    public long getUsersOnVacationQuantity(long enterpriseId) {
        Query nativeQuery = em.createNativeQuery("SELECT COUNT(u.user_id) FROM users u WHERE u.user_enabled = TRUE AND u.user_state = :userState AND u.enterprise_id = :enterpriseId");
        nativeQuery.setParameter("userState", UserState.ON_VACATION.getCode());
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        return ((Number) nativeQuery.getSingleResult()).longValue();
    }

    // tested
    @Override
    public List<User> findAllUsersFromEnterprise(long enterpriseId, long size, long page) {
        Query nativeQuery = em.createNativeQuery("SELECT u.user_id FROM users u WHERE u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE");
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setFirstResult((int)page); //safe cast checked in paginator
        nativeQuery.setMaxResults((int)size);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        if(filteredIds.isEmpty()){
            return List.of();
        }

        final TypedQuery<User> query = em.createQuery("from User where id IN :filteredIds",User.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    // tested
    @Override
    public void delete(long id) {
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
    }

    // tested
    @Override
    public List<User> getNextBirthday(long enterpriseId, LocalDate now) {
        Query nativeQuery = em.createNativeQuery(
                "SELECT u.user_id FROM users u WHERE u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE " +
                        "AND ((EXTRACT(MONTH FROM u.birthday) > EXTRACT(MONTH FROM CAST(:now AS date))) " +
                        "OR (EXTRACT(MONTH FROM u.birthday) = EXTRACT(MONTH FROM CAST(:now AS date)) AND EXTRACT(DAY FROM u.birthday) >= EXTRACT(DAY FROM CAST(:now AS date)))) " +
                        "ORDER BY EXTRACT(MONTH FROM u.birthday), EXTRACT(DAY FROM u.birthday)"
        );
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setParameter("now", now);
        nativeQuery.setMaxResults(10);

        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());
        if ( filteredIds.size() < 10 ) {
            Query nextYearQuery = em.createNativeQuery(
                    "SELECT u.user_id FROM users u " +
                            "WHERE u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE AND " +
                            "( " +
                            "   (EXTRACT(MONTH FROM u.birthday) < EXTRACT(MONTH FROM CAST(:now AS date))) OR " +
                            "   (EXTRACT(MONTH FROM u.birthday) = EXTRACT(MONTH FROM CAST(:now AS date)) AND " +
                            "    EXTRACT(DAY FROM u.birthday) < EXTRACT(DAY FROM CAST(:now AS date))) " +
                            ") " +
                            "ORDER BY EXTRACT(MONTH FROM u.birthday), EXTRACT(DAY FROM u.birthday)"
            );
            nextYearQuery.setParameter("enterpriseId", enterpriseId);
            nextYearQuery.setParameter("now", now);
            nextYearQuery.setMaxResults(10 - filteredIds.size());
            @SuppressWarnings("unchecked")
            List<Long> filteredIds2 = ((List<Number>) nextYearQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());
            // merge ids
            filteredIds.addAll(filteredIds2);
        }

        final TypedQuery<User> query = em.createQuery("from User where id IN :filteredIds", User.class);
        query.setParameter("filteredIds", filteredIds);
        List<User> users = query.getResultList();

        Map<Long, User> userMap = users.stream().collect(Collectors.toMap(User::getUserId, u -> u));
        return filteredIds.stream().map(userMap::get).collect(Collectors.toList());
    }


    private Query findByUserAreaQueryBuilder(UserArea userArea, Long enterpriseId, Long teamId, Boolean asc, long pageSize, long pageNumber){
        String query;
        if ( UserArea.ALL.getCode() == userArea.getCode() ) {
            query = "SELECT u.user_id FROM users u WHERE u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE";
        }else{
            query = "SELECT u.user_id FROM users u WHERE u.user_area = :userArea AND u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE";
        }

        if(teamId!=0){
            query = query.concat(" AND u.user_id IN(SELECT t.user_id FROM team_participants t WHERE t.team_id = :teamId)");
        }
        String orderBy = " ORDER BY u.username " + (asc ? "ASC": "DESC");
        query = query.concat(orderBy);

        Query nativeQuery = em.createNativeQuery(query);
        if ( UserArea.ALL.getCode() != userArea.getCode() ) {
            nativeQuery.setParameter("userArea", userArea.getCode());
        }
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        if(teamId!=0) {nativeQuery.setParameter("teamId", teamId);}
        nativeQuery.setFirstResult((int) (pageNumber));
        nativeQuery.setMaxResults((int) pageSize);
        return nativeQuery;
    }

    // tested
    @Override
    public List<User> findByUserArea(UserArea userArea, Long enterpriseId, Long teamId, Boolean asc, long pageSize, long pageNumber) {
        Query nativeQuery = findByUserAreaQueryBuilder(userArea,enterpriseId,teamId,asc,pageSize,pageNumber);

        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());

        if(filteredIds.isEmpty()){
            return List.of();
        }

        final TypedQuery<User> query = em.createQuery("from User where id IN :filteredIds",User.class);
        query.setParameter("filteredIds", filteredIds);
        List<User> unorderedUsers = query.getResultList();

        Map<Long, User> userMap = unorderedUsers.stream().collect(Collectors.toMap(User::getUserId, u -> u));

        return filteredIds.stream()
                .map(userMap::get)
                .collect(Collectors.toList());
    }

    // tested
    @Override
    public int findAllTeamMembersByUserAreaTotalSize(UserArea userArea, Long enterpriseId, long teamId) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT COUNT(*) FROM users u ");

        // JOIN si teamId ≠ 0
        if (teamId != 0) {
            sb.append("JOIN team_participants t ON t.user_id = u.user_id ");
        }

        sb.append("WHERE u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE ");

        // Filtro por área
        if (userArea != UserArea.ALL) {
            sb.append("AND u.user_area = :userArea ");
        }

        // Filtro por team solo si hubo JOIN
        if (teamId != 0) {
            sb.append("AND t.team_id = :teamId ");
        }

        Query query = em.createNativeQuery(sb.toString())
                .setParameter("enterpriseId", enterpriseId);

        if (userArea != UserArea.ALL) {
            query.setParameter("userArea", userArea.getCode());
        }
        if (teamId != 0) {
            query.setParameter("teamId", teamId);
        }

        return ((Number) query.getSingleResult()).intValue();
    }

    //tested
    @Override
    public int findAllByEnterpriseAmount(long enterpriseId) {
        Query nativeQuery = em.createNativeQuery("SELECT u.user_id FROM users u WHERE u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE");
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).toList();
        return filteredIds.size();
    }


    @Override
    public int requestEvaluations(Long enterpriseId) {
        int updatedCount = em.createQuery(
                        "UPDATE User u SET u.pendingEvaluation = true WHERE u.enterprise.id = :enterpriseId AND u.userEnabled = true AND u.pendingEvaluation <> true")
                .setParameter("enterpriseId", enterpriseId)
                .executeUpdate();
        LOGGER.info("Set {} users as pending evaluation for enterprise {}", updatedCount, enterpriseId);
        return updatedCount;
    }

    @Override
    public int markEvaluationAsDone(Long userId) {
        int updatedCount = em.createQuery(
                        "UPDATE User u SET u.pendingEvaluation = false WHERE u.id = :userId AND u.userEnabled = true AND u.pendingEvaluation <> false")
                .setParameter("userId", userId)
                .executeUpdate();
        LOGGER.info("Set evaluation as done for user {}", userId);
        return updatedCount;
    }

    @Override
    public int cancelEvaluations(long enterpriseId) {
        int updatedCount = em.createQuery("UPDATE User u SET u.pendingEvaluation = false WHERE u.enterprise.id = :enterpriseId AND u.userEnabled = true AND u.pendingEvaluation <> false")
                .setParameter("enterpriseId", enterpriseId)
                .executeUpdate();
        LOGGER.info("Set {} users as not pending evaluation for enterprise {}", updatedCount, enterpriseId);
        return updatedCount;
    }
}