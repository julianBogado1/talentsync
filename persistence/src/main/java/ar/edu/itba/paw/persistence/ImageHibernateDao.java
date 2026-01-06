package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Image;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.Optional;

@Primary
@Repository
public class ImageHibernateDao implements ImageDao {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Image> getImage(long imageId) {
        return Optional.ofNullable(em.find(Image.class, imageId));
    }

    @Override
    public Optional<Image> uploadImage(byte[] image) {
        Image img = new Image(image);
        em.persist(img);
        return Optional.of(img);
    }

    @Override
    public void deleteImageById(long imageId) {
        Image image = em.find(Image.class, imageId);
        if (image != null) {
            em.remove(image);
        }
    }
}
