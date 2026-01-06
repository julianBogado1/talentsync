package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.UserArea;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UserDao {
    /**
     * Creates a user from the given parameters, it connects with the database using jdbc templates.
     *
     * @param username     type unique text, representing the name assigned to the user
     * @param password     type text, representing the users password
     * @param vacLeft      type integer, representing the vacations available of the user
     * @param languageTag  type String, represents the language of the created user
     * @param enterpriseId type long int, represents the enterprise the user will belong to
     * @param birthday     type LocalDate, represents user's date of birth
     * @param email        type String, represents user's email
     * @param role         type int, represents user's role in the enterprise
     * @param userArea     type UserArea, represents the area to which the user belongs to
     * @return a User type
     */
    Optional<User> create(String username, String email, LocalDate birthday, String password, int vacLeft, int role, String languageTag, UserArea userArea, long enterpriseId);

    /**
     * Used to find a User by id in the database
     * @param userId type long serial, represents a user in the database
     * @return A User if it was found or an empty Optional if not.
     */
    Optional<User> findById(long userId);

    /**
     * Finds a User by its id in the database
     * @param username type unique text, representing the name assigned to the user
     * @return A User if it was found or an empty Optional if not.
     */
    Optional<User> findByUsername(String username);

    /**
     * Finds a User by its email in the database
     * @param email type unique text, represents the email assigned to the user
     * @return a User if it was found or an empty Optional if not
     */
    Optional<User> findByEmail(String email);


    /**
     * @param enterpriseId type long int, represents the enterprise the hr user belongs to
     * @param size          type long int, for pagination: quantity of elements returned
     * @param page          type long int, for pagination: offset within the request
     * @return list of all users in the database who are currently on vacation
     */
    List<User> findAllOnVacationUsers(long enterpriseId, int size, int page);

    /**
     * Finds all the users that are in a specific enterprise
     *
     * @param enterpriseId type long serial, used to identify the enterprise.
     * @param page
     * @return A list of users
     */
    List<User> findAllUsersFromEnterprise(long enterpriseId, long size, long page);

    /**
     * @param enterpriseId type long, represents the enterprise the hr user belongs to
     * @return how many users are currently on vacation
     */
    long getUsersOnVacationQuantity(long enterpriseId);

    /**
     * Deletes a user from the database.
     * @param id type long serial, represents a user in the database
     */
    void delete(long id);

    /**
     * Finds users from the given enterprise who have their next birthday after the provided date.
     * @param enterpriseId Enterprise ID.
     * @param now Current date.
     * @return List of users with upcoming birthdays.
     */
    List<User> getNextBirthday(long enterpriseId, LocalDate now);

    /**
     * Finds users by area, optionally filtered by enterprise and team.
     * @param userArea User area.
     * @param enterpriseId Enterprise ID.
     * @param teamId Team ID (optional).
     * @param asc Whether to sort by ascending birthday.
     * @param pageSize Page size for pagination.
     * @param pageNumber Page number for pagination.
     * @return List of users.
     */
    List<User> findByUserArea(UserArea userArea, Long enterpriseId, Long teamId, Boolean asc, long pageSize, long pageNumber);

    /**
     * Gets total number of users in a given user area within an enterprise.
     *
     * @param userArea     User area.
     * @param enterpriseId Enterprise ID.
     * @param teamId
     * @return Number of users.
     */
    int findAllTeamMembersByUserAreaTotalSize(UserArea userArea, Long enterpriseId, long teamId);

    /**
     * Gets total number of users in an enterprise.
     *
     * @param enterpriseId Enterprise ID.
     * @return Number of users.
     */
    int findAllByEnterpriseAmount(long enterpriseId);

    /**
     * Requests self-evaluations for all users in the enterprise.
     * @param enterpriseId Enterprise ID.
     * @return Number of affected rows.
     */
    int requestEvaluations(Long enterpriseId);

    /**
     * Marks the evaluation of a specific user as done.
     * @param userId User ID.
     * @return Number of affected rows.
     */
    int markEvaluationAsDone(Long userId);

    /**
     * Cancels all pending evaluations for the given enterprise.
     * @param enterpriseId Enterprise ID.
     * @return Number of affected rows.
     */
    int cancelEvaluations(long enterpriseId);

}
