package ar.edu.itba.paw.webapp.auth;

import ar.edu.itba.paw.models.DtoUserUpdate;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.models.UserRole;
import ar.edu.itba.paw.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

@Component
public class AuthUserDetailsService implements UserDetailsService {

    private final UserService userService;
    private final Pattern BYCRYPT_PATTERN = Pattern.compile("\\A\\$2a?\\$\\d\\d\\$[./0-9A-Za-z]{53}");

    @Autowired
    public AuthUserDetailsService(final UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(final String userEmail) throws UsernameNotFoundException {
        final User user = userService.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("No user found for email = " + userEmail));

        if (!BYCRYPT_PATTERN.matcher(user.getPassword()).matches()) {
            DtoUserUpdate updateUser = new DtoUserUpdate(
                    user.getUserId(),
                    user.getPassword()
            );

            userService.updateUser(updateUser);
        }

        boolean accountNonExpired = true;
        boolean credentialsNonExpired = true;
        boolean accountNonLocked = true;

        final Set<GrantedAuthority> grantedAuthorities = new HashSet<>();
        int role = user.getRole();
        if (role == UserRole.ADMIN.getCode()) {
            // grants all the roles
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_MANAGER"));
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_HR"));
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_EMPLOYEE"));
        }else if (role == UserRole.MANAGER.getCode()) {
            // grants Manager roles
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_MANAGER"));
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_HR"));
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_EMPLOYEE"));
        }else if (role == UserRole.HR.getCode()) {
            // grants HR roles
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_HR"));
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_EMPLOYEE"));
        }else if ( role == UserRole.EMPLOYEE.getCode() ) {
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_EMPLOYEE"));
        }else {
            // update userRole to employee
            DtoUserUpdate updateUser = new DtoUserUpdate(
                    user.getUserId(),
                    UserRole.EMPLOYEE.getCode()
            );
            userService.updateUser(updateUser);
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_EMPLOYEE"));
        }
        return new AuthUser(userEmail, user.getPassword(), user.getUserEnabled(), accountNonExpired, credentialsNonExpired, accountNonLocked, grantedAuthorities, user.getUsername(), user.getUserId(), user.getEnterprise().getId(), user.getRole(), user.getUserState(), user.getVacLeft(), user.getLanguageTag());
    }
}
