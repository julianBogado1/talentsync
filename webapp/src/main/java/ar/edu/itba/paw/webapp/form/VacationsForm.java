package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.DateRange;
import ar.edu.itba.paw.webapp.form.validation.User;
import ar.edu.itba.paw.webapp.form.validation.VacationDays;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;
import java.util.Date;


@VacationDays(message = "{vacation.form.vacationDaysError}")
@DateRange(message = "{vacation.form.datesRangeError}")
public class VacationsForm {

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Future
    @NotNull
    private LocalDate fromDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Future
    @NotNull
    private LocalDate toDate;

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    @Override
    public String toString() {
        return "VacationForm [from=" + fromDate + ", to=" + toDate + "]";
    }
}

