package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Vacation;
import ar.edu.itba.paw.models.VacationFromUser;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface VacationDao {

    /**
     * Returns a Vacation object if found in the database, given its vacation id
     * @param vacationId type long int, represents the vacation id
     * @return Optional of Vacation, if it's not found, then the optional becomes empty and not null
     */
    Optional<Vacation> getVacationById(long vacationId);

    /**
     * Returns a list of pending vacation requests with username instead of user id
     *
     * @param enterpriseId type long int, represents the enterprise to which the requests belong
     * @param size          type long int, represents how many objects the query returns
     * @param page          type long int, represents the offset within the total quantity given the size
     * @return List of VacationFromUser
     */
    List<VacationFromUser> getPendingVacations(long enterpriseId, long size, long page);

    /**
     * Returns total amount of pending vacations
     * @param enterpriseId type long int, represents the enterprise to which the requests belong
     * @return type long int
     */
    long getPendingVacationsQuantity(long enterpriseId);

    /**
     * Returns a list of accepted vacation requests given a user id
     *
     * @param userId type long int, represents the user id
     * @param size   type long int, represents how many objects the query returns
     * @param page   type long int, represents the offset within the total quantity given the size
     * @return List of Vacation
     */
    List<Vacation> getAcceptedVacationsByUserId(long userId, long size, long page);

    /**
     * Returns total amount of accepted vacations given a user id
     * @param userId type long int, represents the user id
     * @return type long int
     */
    long getAcceptedVacationsByUserIdQuantity(long userId);

    /**
     * Returns a list of the requests that correspond to a user, given by the user id
     *
     * @param userId long int, represents the user id
     * @param size long int, represents the amount of items to retrieve
     * @param page long int, represents the page to retrieve
     * @return List, empty if there are no vacation requests for that user id
     */
    List<Vacation> getVacationsByUserId(long userId, long size, long page);

    /**
     * Returns total amount of vacation requests given a user id
     * @param userId type long int, represents the user id
     * @return type Long
     */
    long getVacationsByUserIdQuantity(long userId);

    /**
     * Deletes vacation requests whose to-date is before the current date
     * @param currentDate type LocalDate, represents today's date
     */
    void deleteOldVacations(LocalDate currentDate);


    /**
     * Returns all accepted vacation requests present in the system
     * @return List<Vacation>
     */
    List<Vacation> getAcceptedVacations();

    /**
     * Get future accepted vacations of the company
     *
     * @param enterpriseId id of the company
     * @param size         long int, represents the amount of items to retrieve
     * @param page         long int, represents the page to retrieve
     * @return list of Vacation object after today's date
     */
    List<VacationFromUser> getFutureVacations(long enterpriseId, long size, long page);

    /**
     * Amount of vacations accepted after today
     * @param enterpriseId id of the company
     * @return number of vacations accepted after today
     */
    long getFutureVacationsQuantity(long enterpriseId);
}
