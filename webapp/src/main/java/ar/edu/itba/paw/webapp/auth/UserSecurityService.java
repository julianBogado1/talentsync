package ar.edu.itba.paw.webapp.auth;

import org.springframework.security.core.Authentication;

public interface UserSecurityService {
    boolean isCorrectUser(final Authentication currentLogUser, final long  userId);
    boolean isCorrectEnterpriseEvent(Authentication currentLogUser, long eventId);
    boolean isCorrectEnterpriseTeam(Authentication currentLogUser, long team_id);
}
