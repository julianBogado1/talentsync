package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.VerificationToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.sql.DataSource;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Repository
public class VerificationTokenHibernateDao implements VerificationTokenDao{
    private final static int EXPIRATION_DAYS = 4;

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<VerificationToken> createToken(String token, long userId, long enterpriseId) {
        VerificationToken vt = new VerificationToken(token, userId, LocalDate.now().plusDays(EXPIRATION_DAYS), enterpriseId);
        em.persist(vt);
        return Optional.of(vt);
    }


    @Override
    public Optional<VerificationToken> findByToken(String token) {
        final TypedQuery<VerificationToken> query = em.createQuery("from VerificationToken as vt where vt.token = :token", VerificationToken.class);
        query.setParameter("token", token);
        return query.getResultList().stream().findFirst();
    }

    @Deprecated
    @Override
    public Optional<VerificationToken> findByUser(long userId) {
        return Optional.ofNullable(em.find(VerificationToken.class, userId));
    }

    @Override
    public void deleteVerificationTokenByToken(String token) {
        em.createQuery("DELETE  from VerificationToken as vt where vt.token =: token")
                .setParameter("token", token)
                .executeUpdate();
    }
}
