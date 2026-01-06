package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Vacation;
import ar.edu.itba.paw.models.VacationFromUser;
import ar.edu.itba.paw.models.VacationState;
import net.bytebuddy.asm.Advice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
public class VacationHibernateDao implements VacationDao {

    private Logger LOGGER = LoggerFactory.getLogger(VacationHibernateDao.class);

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Vacation> getVacationsByUserId(long userId, long size, long page) {
        Query nativeQuery = em.createNativeQuery("SELECT vacation_id FROM vacations WHERE user_id = :id ORDER BY vacation_id ASC");
        nativeQuery.setParameter("id", userId);
        nativeQuery.setFirstResult((int)page);
        nativeQuery.setMaxResults((int)size);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        if (filteredIds.isEmpty()) {
            return List.of();
        }

        final TypedQuery<Vacation> query = em.createQuery("FROM Vacation v WHERE v.vacationId IN :filteredIds ORDER BY v.vacationId ASC", Vacation.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    @Override
    public long getVacationsByUserIdQuantity(long userId) {
        Query nativeQuery = em.createNativeQuery("SELECT COUNT(vacation_id) " +
                                                    "FROM vacations " +
                                                    "WHERE user_id = :userId");
        nativeQuery.setParameter("userId", userId);
        return ((Number) nativeQuery.getSingleResult()).longValue();
    }

    @Override
    public Optional<Vacation> getVacationById(long vacationId) {
        return Optional.ofNullable(em.find(Vacation.class, vacationId));
    }


    @Override
    public List<VacationFromUser> getPendingVacations(long enterpriseId, long size, long page) {

        String q = "SELECT v.vacation_id " +
                "FROM vacations v " +
                "JOIN users u ON v.user_id = u.user_id " +
                "JOIN enterprise e ON u.enterprise_id = e.id " +
                "WHERE v.state = :vacationState AND e.id = :enterpriseId " +
                "ORDER BY v.vacation_id ASC";

        Query nativeQuery = em.createNativeQuery(q);

        nativeQuery.setParameter("vacationState", VacationState.PENDING.getCode());
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setFirstResult((int)page); //safe cast checked in paginator
        nativeQuery.setMaxResults((int)size);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredVacationIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        if (filteredVacationIds.isEmpty()) {
            return List.of();
        }

        TypedQuery<VacationFromUser> typedQuery = em.createQuery(
                "SELECT new ar.edu.itba.paw.models.VacationFromUser(v.vacationId, v.user.username, v.fromDate, v.toDate, v.vacationState) " +
                        "FROM Vacation v JOIN v.user u JOIN u.enterprise e " +
                        "WHERE v.vacationId IN :filteredVacationIds " +
                        "ORDER BY v.vacationId ASC",
                VacationFromUser.class
        );

        typedQuery.setParameter("filteredVacationIds", filteredVacationIds);

        return typedQuery.getResultList();
    }

    @Override
    public long getPendingVacationsQuantity(long enterpriseId) {
        Query nativeQuery = em.createNativeQuery("SELECT COUNT(vacation_id)" +
                "FROM vacations " +
                "JOIN users ON vacations.user_id = users.user_id " +
                "WHERE state = :vacState AND enterprise_id = :enterpriseId");
        nativeQuery.setParameter("vacState", VacationState.PENDING.getCode());
        nativeQuery.setParameter("enterpriseId", enterpriseId);

        return ((Number) nativeQuery.getSingleResult()).longValue();
    }

    @Override
    public List<Vacation> getAcceptedVacationsByUserId(long userId, long size, long page) {
        Query nativeQuery = em.createNativeQuery("SELECT vacation_id FROM vacations WHERE user_id = :id AND state = :state");
        nativeQuery.setParameter("id", userId);
        nativeQuery.setParameter("state", VacationState.ACCEPTED.getCode());
        nativeQuery.setFirstResult((int)page);
        nativeQuery.setMaxResults((int)size);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> filteredIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        final TypedQuery<Vacation> query = em.createQuery("FROM Vacation v WHERE vacationId IN :filteredIds ORDER BY v.vacationId ASC", Vacation.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    @Override
    public long getAcceptedVacationsByUserIdQuantity(long userId) {
        Query nativeQuery = em.createNativeQuery("SELECT COUNT(vacation_id) " +
                "FROM vacations " +
                "WHERE state = :vacState AND user_id = :userId");
        nativeQuery.setParameter("vacState", VacationState.ACCEPTED.getCode());
        nativeQuery.setParameter("userId", userId);

        return ((Number) nativeQuery.getSingleResult()).longValue()  ;
    }

    @Override
    public void deleteOldVacations(LocalDate currentDate) {
        em.createQuery("DELETE FROM Vacation v WHERE v.toDate < :currentDate")
                .setParameter("currentDate", currentDate)
                .executeUpdate();
    }


    @Override
    public List<Vacation> getAcceptedVacations() {
        return em.createQuery("FROM Vacation v WHERE v.vacationState = :state", Vacation.class)
                .setParameter("state", VacationState.ACCEPTED)
                .getResultList();
    }

    @Override
    public List<VacationFromUser> getFutureVacations(long enterpriseId, long size, long page) {
        String q = "SELECT v.vacation_id " +
                "FROM vacations v " +
                "JOIN users u ON v.user_id = u.user_id " +
                "JOIN enterprise e ON u.enterprise_id = e.id " +
                "WHERE v.state = :vacationState AND e.id = :enterpriseId AND v.from_date >= :fromDate " +
                "ORDER BY v.from_date ASC";

        Query nativeQuery = em.createNativeQuery(q);

        nativeQuery.setParameter("vacationState", VacationState.ACCEPTED.getCode());
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setParameter("fromDate", LocalDate.now());
        nativeQuery.setFirstResult((int) page);
        nativeQuery.setMaxResults((int) size);

        @SuppressWarnings("unchecked")
        List<Number> resultList = (List<Number>) nativeQuery.getResultList();
        List<Long> orderedVacationIds = resultList.stream().map(Number::longValue).collect(Collectors.toList());

        if (orderedVacationIds.isEmpty()) {
            return List.of();
        }

        TypedQuery<VacationFromUser> typedQuery = em.createQuery(
                "SELECT new ar.edu.itba.paw.models.VacationFromUser(v.vacationId, v.user.username, v.fromDate, v.toDate, v.vacationState) " +
                        "FROM Vacation v JOIN v.user u JOIN u.enterprise e " +
                        "WHERE v.vacationId IN :orderedVacationIds " +
                        "ORDER BY v.vacationId ASC",
                VacationFromUser.class
        );

        typedQuery.setParameter("orderedVacationIds", orderedVacationIds);

        List<VacationFromUser> unorderedVacations = typedQuery.getResultList();

        Map<Long, VacationFromUser> vacationMap = unorderedVacations.stream()
                .collect(Collectors.toMap(VacationFromUser::getVacationId, vu -> vu));


        return orderedVacationIds.stream()
                .map(vacationMap::get)
                .collect(Collectors.toList());
    }

    @Override
    public long getFutureVacationsQuantity(long enterpriseId) {
        Query nativeQuery = em.createNativeQuery("SELECT COUNT(vacation_id)" +
                "FROM vacations " +
                "JOIN users ON vacations.user_id = users.user_id " +
                "WHERE state = :vacState AND enterprise_id = :enterpriseId AND from_date >= :fromDate");
        nativeQuery.setParameter("vacState", VacationState.ACCEPTED.getCode());
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setParameter("fromDate", LocalDate.now());

        return ((Number) nativeQuery.getSingleResult()).longValue();
    }

}
