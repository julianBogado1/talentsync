package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.webapp.form.validation.NewEmail;
import ar.edu.itba.paw.webapp.form.validation.UniqueEnterpriseName;
import ar.edu.itba.paw.webapp.form.validation.ValidEnterpriseImage;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;


@ValidEnterpriseImage
public class EnterpriseForm {

    @Size(min=1, max=90, message = "{enterpriseForm.size.small.error}")
    @UniqueEnterpriseName(message = "{enterpriseForm.unique.error}")
    private String name;

    @Size(min=1, max=490, message = "{enterpriseForm.size.large.error}")
    private String mission;

    @Size(min=1, max=490, message = "{enterpriseForm.size.large.error}")
    private String values;

    private MultipartFile imageMultipartFile;
    private Image image;

    @Email
    @NotBlank
    @NewEmail(message = "{enterpriseFrom.newEmailError}")
    private String email;



    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getMission() {
        return mission;
    }
    public void setMission(String mission) {
        this.mission = mission;
    }
    public String getValues() {
        return values;
    }
    public void setValues(String values) {
        this.values = values;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public MultipartFile getImageMultipartFile() {
        return imageMultipartFile;
    }
    public void setImageMultipartFile(MultipartFile imageMultipartFile) {
        this.imageMultipartFile = imageMultipartFile;
    }
    public Image getImage() {return image;}
    public void setImage(Image image) {this.image = image;}

    @Override
    public String toString() {
        return "EnterpriseForm [name=" + name + ", mission=" + mission + ", values=" + values + "]";
    }
}
