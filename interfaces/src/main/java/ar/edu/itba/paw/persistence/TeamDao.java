package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Team;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.UserArea;

import java.util.List;
import java.util.Optional;

public interface TeamDao {
    /**
     * Creates a new team.
     * @param teamName Team name.
     * @param teamDescription Team description.
     * @param enterprise Related enterprise.
     * @return Created team or empty if failed.
     */
    Optional<Team> createTeam(String teamName, String teamDescription, Enterprise enterprise);

    /**
     * Updates a team by ID.
     * @param teamId Team ID.
     * @param team Updated team data.
     * @return Updated team.
     */
    Team editTeam(long teamId, Team team);

    /**
     * Deletes a team by ID.
     * @param teamId Team ID.
     */
    void deleteTeam(long teamId);

    /**
     * Lists users not in the given team.
     * @param teamId Team ID.
     * @param teamsSize Page size.
     * @param teamsPage Page number.
     * @return List of users.
     */
    List<User> nonTeamParticipantsbyTeamId(long teamId, long enterprise_id, long teamsSize, long teamsPage);

    /**
     * Lists teams of a user.
     * @param user User.
     * @param teamsSize Page size.
     * @param teamsPage Page number.
     * @return List of teams.
     */
    List<Team> getTeamsByUser(User user, long teamsSize, long teamsPage);

    /**
     * Total user's participating teams
     * @param user User
     * @return Long, total teams quantity
     */
    long getTeamsByUserTotalSize(User user);

    /**
     * Adds a user to a team.
     * @param teamId Team ID.
     * @param userId User ID.
     */
    void addUser(long teamId, long userId);

    /**
     * Removes a user from a team.
     * @param teamId Team ID.
     * @param userId User ID.
     */
    void removeUser(long teamId, long userId);

    /**
     * Gets a team by ID.
     * @param teamId Team ID.
     * @return Team or empty if not found.
     */
    Optional<Team> getTeamById(long teamId);

    /**
     * Lists teams of an enterprise.
     * @param enterprise Enterprise.
     * @return List of teams.
     */
    List<Team> getTeamsByEnterprise(Enterprise enterprise);

    /**
     * Lists teams of an enterprise with pagination.
     * @param enterprise Enterprise.
     * @param teamsSize Page size.
     * @param teamsPage Page number.
     * @return List of teams.
     */
    List<Team> getTeamsByEnterprise(Enterprise enterprise, long teamsSize, long teamsPage);


    /**
     * Gets total number of teams in an enterprise.
     * @param enterprise Enterprise.
     * @return Number of teams.
     */
    long teamsByEnterpriseTotalSize(Enterprise enterprise);

    /**
     * Lists team participants.
     * @param teamId Team ID.
     * @param teamsSize Page size.
     * @param teamsPage Page number.
     * @return List of users.
     */
    List<User> teamParticipantsbyTeamId(long teamId, long teamsSize, long teamsPage);

    /**
     * Gets total number of participants in a team.
     * @param teamId Team ID.
     * @return Number of participants.
     */
    int teamParticipantsbyTeamIdTotalCount(long teamId);
    /**
     * Lists users not in the given team.
     * @param teamId Team ID.
     * @param enterpriseId enterprise id of the team
     * @param userArea User area selected
     * @param asc ascendant (true) or descendent (false)
     * @param teamsSize Page size.
     * @param teamsPage Page number.
     * @return List of users.
     */
    List<User> nonTeamParticipantsByTeamIdFiltered(long teamId, long enterpriseId, UserArea userArea, Boolean asc, long teamsSize, long teamsPage);

    /**
     * Number of non-participant users
     * @param teamId prospect team id
     * @param enterpriseId enterprise id of the team
     * @param userArea user area searched
     * @return number of prospect participants
     */
    int findAllNonTeamParticipantsByTeamIdFiltered(long teamId, long enterpriseId, UserArea userArea);

}
