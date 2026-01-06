package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.Vacation;
import ar.edu.itba.paw.models.VacationState;
import ar.edu.itba.paw.persistence.VacationDao;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.time.LocalDate;
import java.util.Optional;

@RunWith(MockitoJUnitRunner.class)
public class VacationServiceTest {

    @Mock
    private VacationDao vacationDao;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private VacationServiceImpl vacationService;

    private final static long VACATION_ID = 1;
    private final LocalDate FROM_DATE = LocalDate.of(1990, 5, 15);
    private final LocalDate TO_DATE = LocalDate.of(1990, 5, 17);

    @Test
    public void updateVacationIdStateTest() {
        User mockUser = Mockito.mock(User.class);
        Vacation vacation = new Vacation(mockUser, FROM_DATE, TO_DATE, VacationState.PENDING);
        Mockito.when(vacationDao.getVacationById(VACATION_ID)).thenReturn(Optional.of(vacation));

        Optional<Vacation> result = vacationService.updateVacationIdState(VACATION_ID, VacationState.ACCEPTED);

        Assert.assertNotNull(result);
        Assert.assertTrue(result.isPresent());
        Assert.assertEquals(VacationState.ACCEPTED, result.get().getVacationState());
        Assert.assertEquals(VacationState.ACCEPTED, vacation.getVacationState());
    }

    @Test
    public void updateVacationIdStateTestNoUpdateNeeded() {
        User mockUser = Mockito.mock(User.class);
        Vacation vacation = new Vacation(mockUser, FROM_DATE, TO_DATE, VacationState.ACCEPTED);
        Mockito.when(vacationDao.getVacationById(VACATION_ID)).thenReturn(Optional.of(vacation));

        Optional<Vacation> result = vacationService.updateVacationIdState(VACATION_ID, VacationState.ACCEPTED);

        Assert.assertNotNull(result);
        Assert.assertTrue(result.isPresent());
        Assert.assertEquals(VacationState.ACCEPTED, result.get().getVacationState());
        Assert.assertEquals(VacationState.ACCEPTED, vacation.getVacationState());
    }

    @Test
    public void updateVacationIdStateTestVacationNotFound() {
        Optional<Vacation> result = vacationService.updateVacationIdState(99L, VacationState.ACCEPTED);

        Assert.assertNotNull(result);
        Assert.assertFalse(result.isPresent());
    }
}
