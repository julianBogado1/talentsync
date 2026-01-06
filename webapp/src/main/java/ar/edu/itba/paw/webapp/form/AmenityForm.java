package ar.edu.itba.paw.webapp.form;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class AmenityForm {
    @NotBlank
    private String name;
    @NotNull
    private  long enterpriseId;

    public void setName(final String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setEnterpriseId(final long enterpriseId){this.enterpriseId = enterpriseId;}

    public long getEnterpriseId() {return enterpriseId;}
}
