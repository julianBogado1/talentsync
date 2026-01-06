package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.DtoUserUpdate;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.Vacation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RequestsSchedulerServiceImpl implements RequestsSchedulerService{

    private UserService userService;
    private VacationService vacationService;
    private static final Logger LOGGER = LoggerFactory.getLogger(RequestsSchedulerServiceImpl.class);

    @Autowired
    public void RequestsSchedulerService(UserService userService, VacationService vacationService){
        this.userService = userService;
        this.vacationService = vacationService;
    }

    // For testing purposes : @Scheduled(fixedRate = 10000)
    @Scheduled(cron = "0 0 2 * * *")
    @Override
    public void updateUserStatus() {
        LOGGER.info("Running scheduled user status update...");
        LocalDate today = LocalDate.now();

        List<Vacation> acceptedVacations = vacationService.getAcceptedVacations();

        for(Vacation vacation : acceptedVacations){
            long userId = vacation.getUser().getUserId();
            DtoUserUpdate updateUser = new DtoUserUpdate(
                    userId
            );
            if(today.equals(vacation.getFromDate())){
                userService.updateUser(updateUser);
            } else if (today.isAfter(vacation.getToDate())) {
                userService.updateUser(updateUser);
            }
        }
        LOGGER.info("User status update completed.");
    }

    // For testing purposes: @Scheduled(fixedRate = 10000)
    @Scheduled(cron = "0 0 3 * * *")
    @Override
    public void cleanupOldVacationRequests() {
        LOGGER.info("Running scheduled vacation cleanup...");
        LocalDate today = LocalDate.now();
        vacationService.deleteOldVacations(today);
        LOGGER.info("Old vacation request cleanup completed.");
    }
}
