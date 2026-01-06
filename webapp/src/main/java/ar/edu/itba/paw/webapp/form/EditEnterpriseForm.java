package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.UniqueEnterpriseName;

import javax.validation.constraints.Size;

public class EditEnterpriseForm {

    @Size(min=1, max=490, message = "{enterpriseForm.size.large.error}")
    private String mission;

    @Size(min=1, max=490, message = "{enterpriseForm.size.large.error}")
    private String values;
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

    @Override
    public String toString() {
        return "EnterpriseForm [ mission=" + mission + ", values=" + values + "]";
    }
}
