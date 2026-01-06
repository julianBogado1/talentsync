package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Image;

import java.util.Optional;

public interface ImageDao {

    /**
     * Returns an Optional Image by its id
     * @param imageId
     * @return an Optional containing the Image, or an empty Optional if wasn´t found.
     */
    Optional<Image> getImage(long imageId);

    /**
     * Creates a new image
     * @param image
     * @return an Optional containing the new image, or an empty Optional if wasn´t created.
     */
    Optional<Image> uploadImage(byte[] image);

    /**
     * Deletes an Image by its id
     * @param imageId
     */
    void deleteImageById(long imageId);
}
