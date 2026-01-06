package ar.edu.itba.paw.persistence;
import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.services.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Repository
public class AmenityHibernateDao implements AmenityDao{
    private final Logger LOGGER = LoggerFactory.getLogger(RoomHibernateDao.class);
    @PersistenceContext
    private EntityManager em;

    // tested
    @Override
    public Amenity createAmenity(String name, Enterprise enterprise) {
        Amenity amenity = new Amenity(
                name,
                enterprise
        );
        em.persist(amenity);
        return amenity;
    }

    // tested
    @Override
    public List<Amenity> findByEnterprise(Enterprise enterprise) {
        TypedQuery<Amenity> query = em.createQuery(
                "FROM Amenity WHERE enterprise = :enterprise", Amenity.class);
        query.setParameter("enterprise", enterprise);
        return query.getResultList();
    }



    private Optional<Amenity> findById(long amenityId){
        TypedQuery<Amenity> query = em.createQuery("FROM Amenity a WHERE a.id = :amenityId", Amenity.class)
                .setParameter("amenityId", amenityId);
        return query.getResultList().stream().findFirst();
    }

    private void linkAmenity(Amenity amenity_type, Room room) {
        AmenityInstance amenity = new AmenityInstance(
                amenity_type,
                room
        );
        em.persist(amenity);
    }
    @Override
    public void processAmenities(Room room, List<Long> amenities) {
        if(room == null || amenities == null)
            return;
        for (Long a : amenities){
            if (a == null){
                continue;
            }
            Amenity amenity = findById(a).orElse(null);
            if (amenity == null){
                continue;
            }
            linkAmenity(amenity,room)
            ;
        }
    }

    @Override
    public int findByEnterpriseTotalSize(long enterpriseId) {
        Number integer = (Number) em.createNativeQuery("SELECT COUNT(*) FROM amenity_types WHERE enterprise_id = :enterpriseId").setParameter("enterpriseId", enterpriseId).getResultList().get(0);
        return integer == null ? 0 : integer.intValue();

    }
}
