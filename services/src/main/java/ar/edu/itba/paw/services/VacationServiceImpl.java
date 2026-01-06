package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.persistence.VacationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Transactional
@Service
public class VacationServiceImpl implements VacationService {

    private final VacationDao vacationDao;
    private final EmailService emailService;

    @Autowired
    public VacationServiceImpl(VacationDao vacationDao, EmailService emailService) {
        this.vacationDao = vacationDao;
        this.emailService = emailService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vacation> getVacationsByUserId(long userId, long size, long page) {
        return vacationDao.getVacationsByUserId(userId, size, page);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Vacation> getVacationById(long vacationId) {
        return vacationDao.getVacationById(vacationId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VacationFromUser> getPendingVacations(long enterpriseId, long size, long page) {
        return vacationDao.getPendingVacations(enterpriseId, size, page);
    }

    @Override
    public Optional<Vacation> updateVacationIdState(long vacationId, VacationState state) {
        Optional<Vacation> optionalVacation = vacationDao.getVacationById(vacationId);

        if (optionalVacation.isPresent()) {
            Vacation vacation = optionalVacation.get();

            if (vacation.getVacationState() != state) {
                vacation.setVacationState(state);
            }
            return Optional.of(vacation);
        }
        return Optional.empty();
    }

    @Override
    @Transactional(readOnly = true)
    public long getPendingVacationsQuantity(long enterpriseId) {
        return vacationDao.getPendingVacationsQuantity(enterpriseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vacation> getAcceptedVacationsByUserId(long userId, long size, long page) {
        return vacationDao.getAcceptedVacationsByUserId(userId, size, page);
    }

    @Override
    @Transactional(readOnly = true)
    public long getAcceptedVacationsByUserIdQuantity(long userId) {
        return vacationDao.getAcceptedVacationsByUserIdQuantity(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public long getVacationsByUserIdQuantity(long userId) {
        return vacationDao.getVacationsByUserIdQuantity(userId);
    }

    @Override
    public void deleteOldVacations(LocalDate currentDate) {
        vacationDao.deleteOldVacations(currentDate);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vacation> getAcceptedVacations() {
        return vacationDao.getAcceptedVacations();
    }

    @Override
    public List<VacationFromUser> getFutureVacations(long enterpriseId, long size, long page) {
        return vacationDao.getFutureVacations(enterpriseId, size, page);
    }

    @Override
    public long getFutureVacationsQuantity(long enterpriseId) {
        return vacationDao.getFutureVacationsQuantity(enterpriseId);
    }


}
