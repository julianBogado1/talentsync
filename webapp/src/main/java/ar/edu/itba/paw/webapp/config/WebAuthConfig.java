package ar.edu.itba.paw.webapp.config;


import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.auth.UserAuthenticationSuccessHandler;
import ar.edu.itba.paw.webapp.auth.UserSecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

@Configuration
@EnableWebSecurity
@ComponentScan({"ar.edu.itba.paw.webapp.auth"})
public class WebAuthConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserSecurityService userSecurityService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService);
    }

    private String loadSaltFromFile() throws IOException {
        Resource resource = new ClassPathResource("/salt/key.key");
        try (InputStream inputStream = resource.getInputStream()) {
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8).trim();
        }
    }

    @Override
    protected void configure(final HttpSecurity http) throws Exception {
        http.sessionManagement()
                .invalidSessionUrl("/login")
            .and().authorizeHttpRequests()
                .requestMatchers("/","/login","emailcheck").anonymous()
                .requestMatchers("/set_user","/create_user","/create_enterprise").anonymous()
                .requestMatchers("/user/profile", "/user", "/user/request_time_off" ,"/user/rooms/**", "/user/upload_image", "/events", "/images/**", "/user/search").hasRole("EMPLOYEE")
                .requestMatchers("/events/join", "events/leave").access((auth, context) -> new AuthorizationDecision(
                        userSecurityService.isCorrectEnterpriseEvent(auth.get(), Long.parseLong(context.getRequest().getParameter("eventId")))
                ))
                .requestMatchers("/events/create", "/hr/create_user", "/hr/manage_vacations", "/hr/manage_vacations/**", "/hr/manage_rooms", "/hr/manage_rooms/**", "/hr/rooms/createroom").hasRole("HR")
                .requestMatchers("/enterprise/**").hasRole("MANAGER")
                .requestMatchers("/manager/**").hasRole("MANAGER")
                .requestMatchers("/manager/team/{team_id}").access((auth, context) -> new AuthorizationDecision(
                        userSecurityService.isCorrectEnterpriseTeam(auth.get(), Long.parseLong(context.getVariables().get("team_id"))
                        )))
                .anyRequest().authenticated()
            .and().formLogin()
                .loginPage("/login")
                .defaultSuccessUrl("/user", true)
                .usernameParameter("userEmail")
                .passwordParameter("userPassword")
                .successHandler(new UserAuthenticationSuccessHandler(userService))
                .failureUrl("/login?error=true")
            .and().rememberMe()
                .rememberMeParameter("rememberme")
                .rememberMeCookieName("my_user")
                .userDetailsService(userDetailsService())
                .key(loadSaltFromFile())
                .tokenValiditySeconds((int) TimeUnit.DAYS.toSeconds(1))
                .authenticationSuccessHandler(rememberMeSuccessHandler())
            .and().logout()
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID", "my_user")
            .and().exceptionHandling()
                .accessDeniedPage("/403")
            .and().csrf().disable();
    }

    @Bean
    public AuthenticationSuccessHandler rememberMeSuccessHandler() {
        return (request, response, authentication) -> {
            response.sendRedirect(request.getContextPath()+"/user");
        };
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Override
    public void configure(WebSecurity web) throws Exception {
            web.ignoring().requestMatchers("/resources/css/**", "/resources/js/**", "/resources/images/**","/favicon.ico","/403", "/404", "/500", "/401","/400");
    }
}
