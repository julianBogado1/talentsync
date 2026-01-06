package ar.edu.itba.paw.services;


public interface RequestsSchedulerService {
    void updateUserStatus();

    void cleanupOldVacationRequests();
}
