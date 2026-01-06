package ar.edu.itba.paw.webapp.auth;

import ar.edu.itba.paw.models.Event;
import ar.edu.itba.paw.models.Team;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.UserRole;
import ar.edu.itba.paw.services.EventService;
import ar.edu.itba.paw.services.TeamService;
import ar.edu.itba.paw.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service("userSecurityService")
public class UserSecurityServiceImpl implements UserSecurityService {

    private final UserService userService;
    private final EventService es;
    private final TeamService ts;
    private final Logger LOGGER = LoggerFactory.getLogger(UserSecurityServiceImpl.class);

    @Autowired
    public UserSecurityServiceImpl(UserService userService, EventService es, TeamService ts) {
        this.userService = userService;
        this.es = es;
        this.ts = ts;
    }

    @Override
    public boolean isCorrectUser(Authentication currentLogUser, long userId) {
        Optional<User> user = userService.findByEmail(currentLogUser.getName());
        return user.filter(value -> value.getUserId() == userId).isPresent();
    }

    @Override
    public boolean isCorrectEnterpriseEvent(Authentication currentLogUser, long eventId) {

        LOGGER.info("is employee: {}", "ROLE_"+UserRole.EMPLOYEE.name() );

        boolean isEmployee = currentLogUser.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_"+UserRole.EMPLOYEE.name()));
        LOGGER.info("is employee: {}", isEmployee );
        Optional<Event> event = es.findById(eventId);
        Optional<User> user = userService.findByEmail(currentLogUser.getName());
        if (event.isEmpty()|| user.isEmpty() || !isEmployee) {
            return false;
        }
//        LOGGER.info("is employee: {}", event.get().getEnterpriseId() );
//        LOGGER.info("is employee: {}", user.get().getEnterprise().getId() );
        return user.get().getEnterprise().getId() == event.get().getEnterprise().getId();
    }

    @Override
    public boolean isCorrectEnterpriseTeam(Authentication currentLogUser, long team_id) {
        LOGGER.info("is employee: {}", "ROLE_"+UserRole.EMPLOYEE.name() );

        boolean isEmployee = currentLogUser.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_"+UserRole.EMPLOYEE.name()));
        LOGGER.info("is employee: {}", isEmployee );
        Optional<Team> team = ts.getTeamById(team_id);
        Optional<User> user = userService.findByEmail(currentLogUser.getName());
        if (team.isEmpty()|| user.isEmpty() || !isEmployee) {
            return false;
        }
//        LOGGER.info("is employee: {}", event.get().getEnterpriseId() );
//        LOGGER.info("is employee: {}", user.get().getEnterprise().getId() );
        return user.get().getEnterprise().getId() == team.get().getEnterprise().getId();
    }
}
