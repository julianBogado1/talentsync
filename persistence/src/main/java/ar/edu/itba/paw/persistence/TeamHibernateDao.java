package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Team;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.UserArea;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class TeamHibernateDao implements TeamDao {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Team> createTeam(String teamName, String teamDescription, Enterprise enterprise) {
        Team team = new Team(teamName, teamDescription, enterprise);
        em.persist(team);
        return Optional.of(team);
    }

    @Override
    public Team editTeam(long teamId, Team team) {
        Team t = em.find(Team.class, teamId);
        t.setTeamName(team.getTeamName());
        t.setTeamDescription(team.getTeamDescription());

        return t;
    }

    @Override
    public void deleteTeam(long teamId) {
        Team t = em.find(Team.class, teamId);
        if (t != null) {
            em.remove(t);
        }
    }

    @Override
    public void addUser(long teamId, long userId) {
        Team t = em.find(Team.class, teamId);
        User u = em.find(User.class, userId);

        if (t != null && u != null) {
            Boolean exists = t.getParticipants().stream()
                    .anyMatch(tp -> tp.getUser().equals(u));

            if (!exists) {
                t.addParticipant(u);
                em.persist(t);
            }
        }
    }

    @Override
    public void removeUser(long teamId, long userId) {
        Team t = em.find(Team.class, teamId);
        User u = em.find(User.class, userId);

        if (t != null && u != null) {
            t.removeParticipant(u);
        }
    }

    @Override
    public Optional<Team> getTeamById(long teamId) {
        return Optional.ofNullable(em.find(Team.class, teamId));
    }

    @Override
    public List<Team> getTeamsByEnterprise(Enterprise enterprise) {
        Query nativeQuery = em.createQuery("SELECT t.teamId FROM Team t WHERE t.enterprise = :enterprise", Long.class);
        nativeQuery.setParameter("enterprise", enterprise);
        @SuppressWarnings("unchecked")
        List<Long> filteredIds = nativeQuery.getResultList();
        final TypedQuery<Team> query = em.createQuery("FROM Team t WHERE teamId IN :filteredIds", Team.class);
        query.setParameter("filteredIds", filteredIds);
        List<Team> toReturn = query.getResultList();
        Team nullTeam = new Team("-","-",enterprise);
        nullTeam.setTeamId(0);
        toReturn.add(0,nullTeam);
        return toReturn;
    }

    @Override
    public List<Team> getTeamsByEnterprise(Enterprise enterprise, long teamsSize, long teamsPage) {
        int safeSize = (int) Math.max(1, teamsSize);
        Query nativeQuery = em.createQuery("SELECT t.teamId FROM Team t WHERE t.enterprise = :enterprise", Long.class);
        nativeQuery.setParameter("enterprise", enterprise);
        nativeQuery.setFirstResult((int)teamsPage);
        nativeQuery.setMaxResults((int) teamsSize);
        @SuppressWarnings("unchecked")
        List<Long> filteredIds = nativeQuery.getResultList();
        final TypedQuery<Team> query = em.createQuery("FROM Team t WHERE teamId IN :filteredIds", Team.class);
        query.setParameter("filteredIds", filteredIds);
        List<Team> toReturn = query.getResultList();
        return toReturn;
    }

    @Override
    public long teamsByEnterpriseTotalSize(Enterprise enterprise) {
        Query countQuery = em.createQuery("SELECT COUNT(t) FROM Team t WHERE t.enterprise = :enterprise");
        countQuery.setParameter("enterprise", enterprise);
        return (Long) countQuery.getSingleResult();
    }
    @Override
    public List<User> nonTeamParticipantsbyTeamId(long teamId, long enterprise_id,  long teamsSize, long teamsPage) {
        Query nativeQuery = em.createNativeQuery("SELECT u.user_id FROM users u WHERE u.enterprise_id = :enterprise_id AND u.user_id NOT IN(SELECT t.user_id FROM team_participants t WHERE t.team_id = :teamId)");
        nativeQuery.setParameter("enterprise_id", enterprise_id);
        nativeQuery.setParameter("teamId", teamId);
        nativeQuery.setFirstResult((int)teamsPage);
        nativeQuery.setMaxResults((int) teamsSize);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        final TypedQuery<User> query = em.createQuery("from User where id IN :filteredIds",User.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    @Override
    public List<Team> getTeamsByUser(User user, long teamsSize, long teamsPage) {
        Query nativeQuery = em.createNativeQuery("SELECT t.team_id FROM team_participants t WHERE t.user_id = :user_id");
        nativeQuery.setParameter("user_id", user.getUserId());
        nativeQuery.setFirstResult((int)teamsPage);
        nativeQuery.setMaxResults((int) teamsSize);
        @SuppressWarnings("unchecked")
        List<?> filteredIdsRaw = nativeQuery.getResultList();
        List<Long> filteredIds = filteredIdsRaw.stream()
                .map(id -> (id instanceof Number) ? ((Number) id).longValue() : Long.valueOf(id.toString()))
                .toList();
        final TypedQuery<Team> query = em.createQuery("FROM Team t WHERE teamId IN :filteredIds", Team.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    @Override
    public long getTeamsByUserTotalSize(User user) {
        Query countQuery = em.createQuery("SELECT COUNT(t.id) FROM TeamParticipant t WHERE t.user.userId = :userId");
        countQuery.setParameter("userId", user.getUserId());
        return (Long) countQuery.getSingleResult();
    }

    @Override
    public List<User> teamParticipantsbyTeamId(long teamId, long teamsSize, long teamsPage) {
        Query nativeQuery = em.createNativeQuery("SELECT t.user_id FROM team_participants t WHERE t.team_id = :teamId");
        nativeQuery.setParameter("teamId", teamId);
        nativeQuery.setFirstResult((int)teamsPage);
        nativeQuery.setMaxResults((int) teamsSize);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        final TypedQuery<User> query = em.createQuery("from User where id IN :filteredIds",User.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }
    @Override
    public int teamParticipantsbyTeamIdTotalCount(long teamId) {
        Query nativeQuery = em.createNativeQuery("SELECT COUNT(*) FROM team_participants t WHERE t.team_id = :teamId");
        nativeQuery.setParameter("teamId", teamId);
        return ((Number) nativeQuery.getSingleResult()).intValue();
    }

    @Override
    public List<User> nonTeamParticipantsByTeamIdFiltered(long teamId, long enterpriseId, UserArea userArea, Boolean asc, long teamsSize, long teamsPage) {
        Query nativeQuery = nonTeamParticipantsByTeamIdFilteredQueryBuilder(userArea, enterpriseId, teamId, asc, teamsSize, teamsPage);

        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());

        if (filteredIds.isEmpty()) {
            return List.of();
        }

        final TypedQuery<User> query = em.createQuery("from User where id IN :filteredIds", User.class);
        query.setParameter("filteredIds", filteredIds);
        List<User> unorderedUsers = query.getResultList();

        Map<Long, User> userMap = unorderedUsers.stream().collect(Collectors.toMap(User::getUserId,u -> u));

        return filteredIds.stream()
                .map(userMap::get)
                .collect(Collectors.toList());
    }

    private Query nonTeamParticipantsByTeamIdFilteredQueryBuilder(UserArea userArea, Long enterpriseId, Long teamId, Boolean asc, long pageSize, long pageNumber) {
        String q;

        if (UserArea.ALL.getCode() == userArea.getCode()) {
            q = "SELECT u.user_id FROM users u " +
                    "WHERE u.user_enabled = TRUE " +
                    "AND u.enterprise_id = :enterpriseId " +
                    "AND u.user_id NOT IN (SELECT t.user_id FROM team_participants t WHERE t.team_id = :teamId)";
        } else {
            q = "SELECT u.user_id FROM users u " +
                    "WHERE u.user_area = :userArea " +
                    "AND u.user_enabled = TRUE " +
                    "AND u.enterprise_id = :enterpriseId " +
                    "AND u.user_id NOT IN (SELECT t.user_id FROM team_participants t WHERE t.team_id = :teamId)";
        }

        String order = " ORDER BY u.username " + (asc ? "ASC" : "DESC");
        q = q.concat(order);

        Query nativeQuery = em.createNativeQuery(q);

        if (UserArea.ALL.getCode() != userArea.getCode()) {
            nativeQuery.setParameter("userArea", userArea.getCode());
        }

        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setParameter("teamId", teamId);

        nativeQuery.setFirstResult((int) pageNumber);
        nativeQuery.setMaxResults((int) pageSize);

        return nativeQuery;
    }

    @Override
    public int findAllNonTeamParticipantsByTeamIdFiltered(long teamId, long enterpriseId, UserArea userArea) {
        Query nativeQuery;

        if (userArea.getCode() !=  UserArea.ALL.getCode()) {
            nativeQuery = em.createNativeQuery("SELECT u.user_id FROM users u WHERE u.user_area = :userArea AND u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE AND u.user_id NOT IN (SELECT t.user_id FROM team_participants t WHERE t.team_id = :teamId)");
            nativeQuery.setParameter("userArea", Integer.valueOf(userArea.getCode()));
        } else {
            nativeQuery = em.createNativeQuery("SELECT u.user_id FROM users u WHERE u.enterprise_id = :enterpriseId AND u.user_enabled = TRUE AND u.user_id NOT IN (SELECT t.user_id FROM team_participants t WHERE t.team_id = :teamId)");
        }
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setParameter("teamId", teamId);
        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).toList();
        return filteredIds.size();
    }
}
