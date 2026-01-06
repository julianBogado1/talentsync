package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.persistence.ImageDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Transactional
@Service
public class ImageServiceImpl implements ImageService {

    final ImageDao imageDao;

    @Autowired
    public ImageServiceImpl(ImageDao imageDao) {
        this.imageDao = imageDao;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Image> getImage(long imageId) {
        return imageDao.getImage(imageId);
    }

    @Override
    public Image uploadImage(byte[] image) {
        Optional<Image> uploadedImage = imageDao.uploadImage(image);
        if (uploadedImage.isPresent()) {
            return uploadedImage.get();
        } else {
            throw new RuntimeException("Image upload failed, image not found after upload.");
        }
    }

    @Override
    public void deleteImageById(long imageId) {
        imageDao.deleteImageById(imageId);
    }
}
