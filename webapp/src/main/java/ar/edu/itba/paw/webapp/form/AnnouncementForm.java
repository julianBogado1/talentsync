package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.ImageNotEmpty;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;


public class AnnouncementForm {

    @Size(min=1, max=99, message = "{announcement.error.title.size}")
    private String title;

    @Size(min=1, max=499, message = "{announcement.error.description.size}")
    private String description;

    @ImageNotEmpty(message = "{announcement.error.photo.null}")
    @NotNull(message = "{announcement.error.photo.null}")
    private MultipartFile photo;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public MultipartFile getPhoto() {
        return photo;
    }
    public void setPhoto(MultipartFile photo) {
        this.photo = photo;
    }
}
