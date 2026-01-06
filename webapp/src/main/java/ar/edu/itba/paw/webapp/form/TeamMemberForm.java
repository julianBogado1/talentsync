package ar.edu.itba.paw.webapp.form;

public class TeamMemberForm {
    private long userId;
    private long teamId;

    public long getTeamId() {
        return teamId;
    }

    public void setTeamId(long teamId) {
        this.teamId = teamId;
    }

    public long getUserId() {
        return userId;
    }
    public void setUserId(long userId) {
        this.userId = userId;
    }
}
