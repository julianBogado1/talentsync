package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.services.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class ImageController {

    private ImageService is;
    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    @Autowired
    public ImageController(ImageService is) {
        this.is = is;
    }

    @RequestMapping(method = RequestMethod.GET, path = "/user/upload_image")
    public ModelAndView uploadImage() {
        return new ModelAndView("image/upload_image");
    }

    @PostMapping("/user/upload_image")
    public ModelAndView uploadImage(@RequestParam("image") MultipartFile image) throws IOException {
        byte[] imageBytes = image.getBytes();
        Image img = is.uploadImage(imageBytes);
        return new ModelAndView("redirect:/images/" + img.getId());
    }


    @RequestMapping(method = RequestMethod.GET, path = "/images/{image_id:\\d+}", produces = MediaType.IMAGE_JPEG_VALUE)
    public @ResponseBody byte[] getImage(@PathVariable("image_id") long id) {
        Optional<Image> image = is.getImage(id);
        return image
                .orElseThrow(()->new RuntimeException("Could not find image id: " + id))
                .getImage();
    }
}
