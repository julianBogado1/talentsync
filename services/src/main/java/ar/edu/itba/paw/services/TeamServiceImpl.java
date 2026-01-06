package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Team;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.UserArea;
import ar.edu.itba.paw.persistence.TeamDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class TeamServiceImpl implements TeamService {

    private final TeamDao teamDao;

    @Autowired
    public TeamServiceImpl(TeamDao teamDao) {
        this.teamDao = teamDao;
    }

    @Override
    public Optional<Team> createTeam(String teamName, String teamDescription, Enterprise enterprise) {
        return teamDao.createTeam(teamName, teamDescription, enterprise);
    }

    @Override
    public Team editTeam(long teamId, Team team) {
        return teamDao.editTeam(teamId, team);
    }

    @Override
    public void deleteTeam(long teamId) {
        teamDao.deleteTeam(teamId);
    }

    @Override
    public void addUser(long teamId, long userId) {
        teamDao.addUser(teamId, userId);
    }

    @Override
    public void removeUser(long teamId, long userId) {
        teamDao.removeUser(teamId, userId);
    }

    @Override
    public Optional<Team> getTeamById(long teamId) {
        return teamDao.getTeamById(teamId);
    }

    @Override
    public List<Team> getTeamsByEnterprise(Enterprise enterprise, long teamsSize, long teamsPage) {
        return teamDao.getTeamsByEnterprise(enterprise, teamsSize, teamsPage);
    }
    @Override
    public List<Team> getTeamsByEnterprise(Enterprise enterprise) {
        return teamDao.getTeamsByEnterprise(enterprise);
    }

    @Override
    public List<User> nonTeamParticipantsbyTeamId(long teamId, long enterprise_id, long teamsSize, long teamsPage) {
        return teamDao.nonTeamParticipantsbyTeamId(teamId, enterprise_id, teamsSize, teamsPage);
    }

    @Override
    public List<Team> getTeamsByUser(User user, long teamsSize, long teamsPage) {
        return teamDao.getTeamsByUser(user,teamsSize,teamsPage);
    }

    @Override
    public long getTeamsByUserTotalSize(User user) {
        return teamDao.getTeamsByUserTotalSize(user);
    }

    @Override
    public long teamsByEnterpriseTotalSize(Enterprise enterprise) {
        return teamDao.teamsByEnterpriseTotalSize(enterprise);
    }

    @Override
    public List<User> teamParticipantsbyTeamId(long teamId, long teamsSize, long teamsPage) {
        return teamDao.teamParticipantsbyTeamId(teamId, teamsSize, teamsPage);
    }
    @Override
    public int teamParticipantsbyTeamIdTotalCount(long teamId){
        return teamDao.teamParticipantsbyTeamIdTotalCount(teamId);
    }

    @Override
    public List<User> nonTeamParticipantsByTeamIdFiltered(long teamId, long enterpriseId, UserArea userArea, Boolean asc, long teamsSize, long teamsPage) {
        return teamDao.nonTeamParticipantsByTeamIdFiltered(teamId, enterpriseId, userArea, asc, teamsSize, teamsPage);
    }

    @Override
    public int findAllNonTeamParticipantsByTeamIdFiltered(long teamId, long enterpriseId, UserArea userArea) {
        return teamDao.findAllNonTeamParticipantsByTeamIdFiltered(teamId, enterpriseId, userArea);
    }
}
