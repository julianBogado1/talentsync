package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Announcement;
import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.models.User;
import org.postgresql.core.NativeQuery;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class AnnouncementHibernateDao implements AnnouncementDao {

    @PersistenceContext
    private EntityManager em;

    private static final int UPCOMING_SIZE = 5;
    private static final int UPCOMING_OFFSET = 0;

    // tested
    @Override
    public Optional<Announcement> createAnnouncement(String title, String description, Image banner, User user, LocalDateTime date){
        Announcement a = new Announcement(
                title,
                description,
                banner,
                date,
                user.getEnterprise()
        );
        em.persist(a);
        return Optional.of(a);
    }

    // tested
    @Override
    public List<Announcement> findAll(long enterpriseId, long size, long page) {
        Query nativeQuery = em.createNativeQuery("SELECT announcement_id FROM announcements a where a.enterprise_id = :enterprise_id");
        nativeQuery.setParameter("enterprise_id", enterpriseId);
        nativeQuery.setFirstResult((int) page);
        nativeQuery.setMaxResults((int) size);

        @SuppressWarnings("unchecked")
        List<Long> ids = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());

        if(ids.isEmpty()){
            return List.of();
        }

        final TypedQuery<Announcement> query = em.createQuery("from Announcement where id in :ids", Announcement.class);
        query.setParameter("ids", ids);
        return query.getResultList();
    }

    @Override
    public long findAllTotalSize(long enterpriseId) {
        return UPCOMING_SIZE;
    }

    // tested
    @Override
    public List<Announcement> getUpcoming(long enterpriseId) {
        return findAll(enterpriseId, UPCOMING_SIZE, UPCOMING_OFFSET);
    }
}
