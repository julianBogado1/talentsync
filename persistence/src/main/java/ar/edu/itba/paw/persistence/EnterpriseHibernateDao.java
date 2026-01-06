package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Event;
import ar.edu.itba.paw.models.Image;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Primary
@Repository
public class EnterpriseHibernateDao implements EnterpriseDao {

    @PersistenceContext
    private EntityManager entityManager;
    private final Logger LOGGER = LoggerFactory.getLogger(EnterpriseHibernateDao.class);

    // tested
    @Override
    public Optional<Enterprise> create(String name, String mission, String values, Image photo) {
        Enterprise enterprise = new Enterprise(
                name,
                mission,
                values,
                photo,
                LocalDate.now()
        );
        entityManager.persist(enterprise);
        return Optional.of(enterprise);
    }

    // tested
    @Override
    public Optional<Enterprise> findById(long id) {
        return Optional.ofNullable(entityManager.find(Enterprise.class, id));
    }

    // tested
    @Override
    public Optional<Enterprise> findByName(String name) {
        TypedQuery<Enterprise> query = entityManager.createQuery(
                        "SELECT e FROM Enterprise as e WHERE e.name = :name", Enterprise.class)
                .setParameter("name", name);

        return query.getResultList().stream().findFirst();
    }

    // tested
    @Override
    public List<Enterprise> findAll(long size, long page) {
        return entityManager.createQuery(
                        "FROM Enterprise as e", Enterprise.class
                )
                .setFirstResult((int)page) //safe cast checked in paginator
                .setMaxResults((int)size).getResultList();
    }

    //tested
    @Override
    public long findEnterprisesAmount() {
        return entityManager.createQuery(
                        "FROM Enterprise as e", Enterprise.class
                ).getResultList().size();
    }
}
