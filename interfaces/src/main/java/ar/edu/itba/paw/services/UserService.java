package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.*;
import org.springframework.security.core.GrantedAuthority;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface UserService {

    /**
     * Creates a new User based on the given parameters
     *
     * @param enterpriseId type long int, represents the enterprise the user belongs to
     * @param username     type String, represents the user's name
     * @param email        type String, represents the user's email
     * @param birthday     type LocalDate, represents the user's date of birth
     * @param vacLeft      type int, represents the default amount of vacations the user can request
     * @param role         type int, represents the user's role
     * @param languageTag  type String, represents the created user's language
     * @param fromHr
     * @return Optional<User>
     */
    Optional<User> createUser(long enterpriseId, String username, String email, LocalDate birthday, int vacLeft, int role, String languageTag, UserArea userArea, boolean fromHr);

    /**
     * Updates an existing User given the parameters
     *
     * @param updateUser@return Optional<User>
     */
    Optional<User> updateUser(DtoUserUpdate updateUser);

    /**
     * Deletes a user from the system
     * @param id type long int, represents the user to be deleted
     */
    void deleteUser(long id);

    /**
     * Finds a user given its id
     * @param id type long int, represents the to-be-found user id
     * @return Optional<User>, if not found then its empty
     */
    Optional<User> findById(long id);

    /**
     * Finds a user given its name
     * @param username type String, represents the to-be-found user name
     * @return Optional<User>, if not found then its empty
     */
    Optional<User> findByUsername(String username);

    /**
     * Finds a user given its email
     * @param email type String, represents the to-be-found user email
     * @return Optional<User>, if not found then its empty
     */
    Optional<User> findByEmail(String email);

    /**
     * Updates user´s remaining vacation days
     *
     * @param user          type int, represents the user
     * @param vacation
     * @param vacationState
     */
    Optional<User> updateUserVacLeft(User user, Vacation vacation, VacationState vacationState);

    List<User> findAllUsersFromEnterprise(long enterpriseId, long size, long offset);
    /**
     * Finds all users who are currently on a vacation leave
     *
     * @param enterpriseId type long int, represents the enterprise the hr user belongs to
     * @param size         type long int, for pagination: quantity of elements returned
     * @param page         type long int, for pagination: offset within the request
     * @return List<User>, empty if there are none
     */
    List<User> findAllOnVacationUsers(long enterpriseId, int size, int page);

    /**
     * @param enterpriseId type long, represents the enterprise the hr user belongs to
     * @return long int, how many users are currently on vacation leave
     */
    long getUsersOnVacationQuantity(long enterpriseId);

    /**
     * Updates user auth status
     * @param userId
     * @param enabled
     * @param token
     */
    void updateUserAuthenticationStatus(long userId, boolean enabled, String token);

    /**
     * Finds users from the given enterprise who have their next birthday after the provided date.
     * @param enterpriseId Enterprise ID.
     * @return List of users with upcoming birthdays.
     */
    List<User> getNextBirthday(long enterpriseId);

    /**
     * Checks if the user is HR
     * @param authorities type Collection<GrantedAuthority>, represents the authorities of the user
     * @return type boolean, true if the user is HR
     */
    boolean isHR(Collection<GrantedAuthority> authorities);

    /**
     * Returns a new UserRole array wit ROLE_MANAGER inside
     * @return UserRole[], array with ROLE_MANAGER inside
     */
    UserRole[] getManagerRoleArray();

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
    Integer findAllTeamMembersByUserAreaTotalSize(UserArea userArea, Long enterpriseId, long teamId);

    /**
     * Gets total number of users in an enterprise.
     * @param enterpriseId Enterprise ID.
     * @return Number of users.
     */
    Integer findAllByEnterpriseAmount(long enterpriseId);

    /**
     * Enables user and updates the given parameters (those who are not null)
     *
     * @param token    type VerificationToken, represents the token of the given user
     * @param userId
     * @param password
     * @param jobTitle
     * @param bio
     * @return Optional<User>
     */
    Optional<User> enableAndUpdateUser(String token, long userId, String password, String jobTitle, String bio);

    /**
     * Creates a vacation request for a user
     * @param userId
     * @param fromDate
     * @param toDate
     */
    void createVacation(long userId, LocalDate fromDate, LocalDate toDate);

    /**
     * Requests self-evaluations for all users in the enterprise.
     * @param enterpriseId Enterprise ID.
     * @return Number of affected rows.
     */
    void requestEvaluations(Long enterpriseId);

    /**
     * Marks the evaluation of a specific user as done.
     * @param userId User ID.
     * @return Number of affected rows.
     */
    void markEvaluationAsDone(Long userId);

    /**
     * Cancels all pending evaluations for the given enterprise.
     * @param enterpriseId Enterprise ID.
     * @return Number of affected rows.
     */
    void cancelEvaluations(long enterpriseId);
}