package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.webapp.form.validation.ValidImage;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;


import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;
import java.util.Date;

@ValidImage()
public class SettingsForm {


//    @NotNull(message = "{SettingsForm.image}")
    private MultipartFile image;

//    @AssertTrue(message = "{SettingsForm.image}")
//    public boolean isImageNotEmpty() {
//        return image != null && !image.isEmpty();
//    }

    @Size(min = 1, max = 100, message = "{SettingsForm.title}")
    private String title;

    @Size(min = 1, max = 255, message = "{SettingsForm.bio}")
    private String bio;

    @NotNull
    private String language;

    private Image userImage;


    public MultipartFile getImage() {
        return image;
    }

    public void setImage(MultipartFile image) {
        this.image = image;
    }
//
//    public Date getBirthday() {
//        return birthday;
//    }
//
//    public void setBirthday(Date birthday) {
//        this.birthday = birthday;
//    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
    public Image getUserImage() {
        return userImage;
    }
    public void setUserImage(Image userImage) {
        this.userImage = userImage;
    }
}
