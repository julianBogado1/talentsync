package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "teams")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "team_id_seq")
    @SequenceGenerator(sequenceName = "team_id_seq", name = "team_id_seq", allocationSize = 1)
    @Column(name = "team_id")
    private long teamId;

    @Column(name = "team_name")
    private String teamName;

    @Column(name = "team_description")
    private String teamDescription;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TeamParticipant> participants = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enterprise_id", nullable = false)
    private Enterprise enterprise;

    Team() {
        // For Hibernate
    }

    public Team(String teamName, String teamDescription, Enterprise enterprise) {
        this.teamName = teamName;
        this.teamDescription = teamDescription;
        this.enterprise = enterprise;
    }

    public long getTeamId() {
        return teamId;
    }

    public void setTeamId(long teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getTeamDescription() {
        return teamDescription;
    }

    public void setTeamDescription(String teamDescription) {
        this.teamDescription = teamDescription;
    }

    public List<TeamParticipant> getParticipants() {
        return participants;
    }

    public void addParticipant(User user) {
        TeamParticipant participant = new TeamParticipant(user, this);
        participants.add(participant);
    }

    public void removeParticipant(User user) {
        participants.removeIf(tp -> tp.getUser().equals(user));
    }

    public Enterprise getEnterprise() {
        return enterprise;
    }

    public void setEnterprise(Enterprise enterprise) {
        this.enterprise = enterprise;
    }

}
