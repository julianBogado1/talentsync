package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.services.*;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.*;
import ar.edu.itba.paw.webapp.form.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.core.env.Environment;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ViewResolver;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
public class UserController {
    
    private final UserService us;
    private final EnterpriseService es;
    private final VacationService vs;
    private final ViewResolver viewResolver;
    private final ReservationService rs;
    private final ImageService is;
    private final EventService evs;
    private final VerificationTokenService vts;
    private final AnnouncementService as;
    private final TeamService ts;
    private final Environment env;
    private final Logger LOGGER = LoggerFactory.getLogger(EventController.class);
    private AuthenticationManager authenticationManager;

    @Autowired
    @Qualifier("basePath")
    private String basePath;
    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    public UserController(UserService userService, EventService eventService, ImageService imageService, EnterpriseService enterpriseService, @Qualifier("viewResolver") ViewResolver viewResolver, VacationService vacationService, ReservationService reservationService, VerificationTokenService verificationTokenService, AnnouncementService as, Environment env, String basePath, SelfEvaluationService ses, TeamService ts, AuthenticationManager authenticationManager) {
        this.us = userService;
        this.viewResolver = viewResolver;
        this.es = enterpriseService;
        this.vs = vacationService;
        this.rs = reservationService;
        this.is = imageService;
        this.evs = eventService;
        this.vts=verificationTokenService;
        this.as = as;
        this.ts = ts;
        this.env = env;
        this.basePath = basePath;
        this.authenticationManager = authenticationManager;
    }


    @RequestMapping("/user")
    public ModelAndView userDashboardLanding(
            @ModelAttribute("userDashboardPaginator") Paginator paginator,
            @AuthenticationPrincipal AuthUser authUser,
            @ModelAttribute("userProfileTeamsPaginator") Paginator teamsPaginator
            ){
        int reservedRoomsSize = paginator.getLimit();
        int reservedRoomsPage = paginator.getOffset();
        long reservedRoomsCurrentPage = paginator.getPage();
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "main/dashboard");
        mav.addObject("pageTitle", "home.title");

        //events
        mav.addObject("events", evs.getUpcoming(us.findById(user.getUserId()).get()));

        //user
        mav.addObject("user_id", authUser.getUserId());
        mav.addObject("user", user);
        mav.addObject("username", authUser.getName());
        mav.addObject("isHR", us.isHR(authUser.getAuthorities()));

        //reservations
        mav.addObject("reservations", rs.reservationsByUserId(authUser.getUserId(), reservedRoomsSize, reservedRoomsPage));
        mav.addObject("reservedRoomsTotalSize", Paginator.computePaginatorTotalSize(rs.reservationsByUserIdTotalSize(user.getUserId()), reservedRoomsSize));
        mav.addObject("reservedRoomsSize", reservedRoomsSize);
        mav.addObject("reservedRoomsCurrentPage", reservedRoomsCurrentPage);

        //enterprise
        Enterprise enterprise = es.findById(user.getEnterprise().getId()).orElseThrow(EnterpriseNotFoundException::new);
        mav.addObject("enterprise",enterprise);

        //birthday
        LOGGER.debug("####USer: {}", us.getNextBirthday(authUser.getEnterpriseId()));
        LOGGER.debug("###User_ID: {}", authUser.getEnterpriseId());
        List<User> nextBirthdays= us.getNextBirthday(authUser.getEnterpriseId());
        mav.addObject("nextBirthday",(nextBirthdays.isEmpty() ?  nextBirthdays : nextBirthdays.getFirst()));
        mav.addObject("birthdayList",(nextBirthdays));

        //announcements
        mav.addObject("announcementsSize", as.findAllTotalSize(user.getEnterprise().getId()));
        mav.addObject("announcements", as.getUpcoming(user.getEnterprise().getId()));

        //Teams
        int teamsSize = teamsPaginator.getLimit();
        int teamsPage = teamsPaginator.getOffset();
        long teamsCurrentPage = teamsPaginator.getPage();
        List<Team> teams = ts.getTeamsByUser(user, teamsSize, teamsPage);
        mav.addObject("teams", teams);
        mav.addObject("teamsTotalSize", Paginator.computePaginatorTotalSize(ts.getTeamsByUserTotalSize(user), (int) teamsSize));
        mav.addObject("teamsSize", teamsSize);
        mav.addObject("teamsCurrentPage", teamsCurrentPage);

        return mav;
    }

    @RequestMapping("/user/profile")
    public ModelAndView userProfile(@ModelAttribute("userProfileEventsPaginator") Paginator eventsPaginator,
                                    @ModelAttribute("userProfileVacationsPaginator") Paginator vacationsPaginator,
                                    @ModelAttribute("userProfileReservationsPaginator") Paginator reservedRoomsPaginator,
                                    @ModelAttribute("userProfileTeamsPaginator") Paginator teamsPaginator,
                                    @ModelAttribute("reservationForm") final deleteReservationForm form,
                                    @AuthenticationPrincipal AuthUser authUser

    ) {
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        int vacationOffset = vacationsPaginator.getOffset();
        int vacationLimit = vacationsPaginator.getLimit();
        long vacationCurrentPage = vacationsPaginator.getPage();
        int reservedRoomsOffset = reservedRoomsPaginator.getOffset();
        int reservedRoomsLimit = reservedRoomsPaginator.getLimit();
        long reservedRoomsCurrentPage = reservedRoomsPaginator.getPage();
        int eventsOffset = eventsPaginator.getOffset();
        int eventsLimit = eventsPaginator.getLimit();
        long eventsCurrentPage = eventsPaginator.getPage();
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "main/profile");
        mav.addObject("pageTitle", "profile.title");
        mav.addObject("user_id", authUser.getUserId());
        mav.addObject("user", user);

        //vacations
        mav.addObject("vacations", vs.getVacationsByUserId(authUser.getUserId(), vacationLimit, vacationOffset));
        mav.addObject("vacationSize", vacationLimit);
        mav.addObject("vacationCurrentPage", vacationCurrentPage);
        mav.addObject("vacationsTotalSize", Paginator.computePaginatorTotalSize(vs.getVacationsByUserIdQuantity(user.getUserId()), vacationLimit) );

        //reservations
        mav.addObject("reservations", rs.reservationsByUserId(authUser.getUserId(), reservedRoomsLimit, reservedRoomsOffset));
        mav.addObject("reservedRoomsSize", reservedRoomsLimit);
        mav.addObject("reservedRoomsCurrentPage", reservedRoomsCurrentPage);
        mav.addObject("deleteReservationForm",form);
        mav.addObject("reservedRoomsTotalSize", Paginator.computePaginatorTotalSize(rs.reservationsByUserIdTotalSize(user.getUserId()), reservedRoomsLimit));


        //events
        mav.addObject("eventsSize", eventsLimit);
        mav.addObject("eventsPage", eventsOffset);
        mav.addObject("eventsCurrentPage", eventsCurrentPage);
        mav.addObject("events", evs.findAllByUser(user,eventsLimit, eventsOffset));
        mav.addObject("eventsTotalSize",  Paginator.computePaginatorTotalSize(evs.findAllByUserTotalSize(user), eventsLimit));

        //teams
        long teamsOffset = teamsPaginator.getOffset();
        long teamsLimit = teamsPaginator.getLimit();
        long teamsCurrentPage = teamsPaginator.getPage();
        List<Team> teams = ts.getTeamsByUser(user, teamsLimit, teamsOffset);
        mav.addObject("teams", teams);
        mav.addObject("teamsTotalSize", Paginator.computePaginatorTotalSize(ts.getTeamsByUserTotalSize(user), (int) teamsLimit));
        mav.addObject("teamsLimit", teamsLimit);
        mav.addObject("teamsCurrentPage", teamsCurrentPage);

        return mav;
    }

    @RequestMapping(value = "/hr/create_user", method = RequestMethod.GET)
    public ModelAndView createUserForm(@ModelAttribute("createUserForm") final CreateUserForm createUserForm, @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "main/register");
        mav.addObject("pageTitle", "register.title");
        mav.addObject("userArea", UserArea.values());
        mav.addObject("roles", UserRole.values());
        mav.addObject("lang", authUser.getLanguageTag());
        mav.addObject("enterprises", es.findAll(10,1 ));
        mav.addObject("url", "/hr/create_user");
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        mav.addObject("user", user);
        return mav;
    }

    @RequestMapping(value = "/hr/create_user", method = {RequestMethod.POST})
    public ModelAndView register(@Valid @ModelAttribute("createUserForm") final CreateUserForm createUserForm,
                                 final BindingResult errors, HttpServletRequest request, @AuthenticationPrincipal AuthUser authUser) {

        if(errors.hasErrors()){
            return createUserForm(createUserForm,authUser);
        }
        createUserForm.setEnterpriseId(authUser.getEnterpriseId());
        User user = us.createUser(authUser.getEnterpriseId(), createUserForm.getUsername(),createUserForm.getEmail(), createUserForm.getBirthday(), Defaults.getDefaultVacations(), createUserForm.getRole().getCode(), LocaleContextHolder.getLocale().toLanguageTag(), createUserForm.getUserArea(), true).orElseThrow(UserNotCreatedException::new);
        return new ModelAndView("redirect:/user");
    }

    @RequestMapping(value="/set_user", method = RequestMethod.GET)
    public ModelAndView setUserForm(@RequestParam("token") String token,
                                    @ModelAttribute("setUserDetailsForm")SetUserDetailsForm setUserDetailsForm){

        ModelAndView mav = new ModelAndView("main/set_user");
        VerificationToken verificationToken = vts.findByToken(token).orElseThrow(InvalidTokenException::new);
        LOGGER.info("####User verification token: {}", verificationToken.getUserId());
        mav.addObject("user_id", verificationToken.getUserId());
        mav.addObject("token", token);
        return mav;
    }

    @RequestMapping(value="/set_user", method = RequestMethod.POST)
    public ModelAndView setUser(@RequestParam("token") String token,
                                @Valid @ModelAttribute("setUserDetailsForm") SetUserDetailsForm setUserDetailsForm,
                                final BindingResult errors,
                                HttpServletRequest request ){
        if(errors.hasErrors()){
            return setUserForm(token, setUserDetailsForm);
        }

        Optional<User> user = us.enableAndUpdateUser(token, setUserDetailsForm.getUserId(), setUserDetailsForm.getPassword(), setUserDetailsForm.getJobTitle(), setUserDetailsForm.getBio() );
        if (user.isEmpty() )
            throw new InvalidTokenException("Invalid token");
        autoLoginUser(user.get().getUserEmail(), setUserDetailsForm.getPassword(), request );
        return new ModelAndView("redirect:/user");
    }

    private void autoLoginUser(String email, String password, HttpServletRequest request) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        Authentication authenticated = authenticationManager.authenticate(authToken);

        SecurityContextHolder.getContext().setAuthentication(authenticated);

        request.getSession().setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                SecurityContextHolder.getContext()
        );

    }

    @RequestMapping(value = "/settings", method = RequestMethod.GET)
    public ModelAndView settings(@ModelAttribute("settingsForm") final SettingsForm settingsForm, @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "main/settings");
        mav.addObject("pageTitle", "settings.title");

        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);

        settingsForm.setBio(user.getBio());
        settingsForm.setTitle(user.getTitle());
        settingsForm.setLanguage(user.getLanguageTag());

        mav.addObject("user", user);
        mav.addObject("languages", LanguageOption.values());
        return mav;
    }

    @RequestMapping(value ="/settings", method = RequestMethod.POST)
    public ModelAndView updateSettings(@Valid @ModelAttribute("settingsForm") final SettingsForm settingsForm,
                                       final BindingResult errors,
                                       @AuthenticationPrincipal AuthUser authUser){
        if (errors.hasErrors()) {
            return settings(settingsForm,authUser);
        }
        authUser.setLanguageTag(settingsForm.getLanguage());

        DtoUserUpdate updateUser = new DtoUserUpdate(
                authUser.getUserId(),
                settingsForm.getTitle(),
                settingsForm.getBio(),
                settingsForm.getLanguage(),
                settingsForm.getUserImage()
        );
        // User u = us.findById(authUser.getUserid()).orElseThrow(UserNotFoundException::new);
        us.updateUser(updateUser);
        return new ModelAndView("redirect:/user/profile");
    }

    @RequestMapping(value="/create_user", method = RequestMethod.GET)
    public ModelAndView anonymousCreateUser(
            @ModelAttribute("createUserForm") final CreateUserForm createUserForm,
            @RequestParam("email") String email,
            @RequestParam("enterpriseId") long enterpriseId) {
        createUserForm.setEmail(email);
        createUserForm.setEnterpriseId(enterpriseId);
        LOGGER.info("####EnterpriseID: {}", enterpriseId);
        ModelAndView mav = new ModelAndView("main/register");
        mav.addObject("roles", us.getManagerRoleArray());
        mav.addObject("userArea", UserArea.values());
        mav.addObject("enterprises", es.findAll(10,1 ));
        mav.addObject("enterpriseId", enterpriseId);
        mav.addObject("url", "/create_user");
        return mav;
    }

    @RequestMapping(value = "/create_user", method = RequestMethod.POST)
    public ModelAndView anonymousCreateUser(@Valid @ModelAttribute("createUserForm") final CreateUserForm createUserForm,
                                 final BindingResult errors,
                                 @RequestParam("enterpriseId") long enterpriseId){

        if(errors.hasErrors()){
            return anonymousCreateUser(createUserForm, createUserForm.getEmail(), enterpriseId);
        }
        LOGGER.info("####EnterpriseID: {}", enterpriseId);
        User user = us.createUser(enterpriseId,
                createUserForm.getUsername(),
                createUserForm.getEmail(),
                createUserForm.getBirthday(),
                Defaults.getDefaultVacations(),
                createUserForm.getRole().getCode(),
                LocaleContextHolder.getLocale().toLanguageTag(), createUserForm.getUserArea(), false).orElseThrow(UserNotCreatedException::new);
        return new ModelAndView("redirect:/emailcheck");
    }


    @RequestMapping(value="/user/search", method = RequestMethod.GET)
    public ModelAndView searchUser(@RequestParam(value = "tag", required = false) UserArea userArea,
                                   @RequestParam(value = "team", defaultValue = "0", required = false) long teamId,
                                   @RequestParam(name = "asc", required = false) Boolean asc,
                                   @ModelAttribute("searchUserPaginator") Paginator paginator,
                                   @AuthenticationPrincipal AuthUser authUser){
        int usersSize = paginator.getLimit();
        int usersPage = paginator.getOffset();
        long usersCurrentPage = paginator.getPage();
        User u = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "search_users/search_users");
        mav.addObject("pageTitle", "search.title");
        mav.addObject("tagsList", UserArea.values());
        mav.addObject("lang", authUser.getLanguageTag());
        mav.addObject("teamList",ts.getTeamsByEnterprise(u.getEnterprise()));
        mav.addObject("user", u);

        if (userArea != null && asc != null) {

            List<User> users = us.findByUserArea(userArea, u.getEnterprise().getId(), teamId, asc, usersSize, usersPage);
            Integer totalUsers = us.findAllTeamMembersByUserAreaTotalSize(userArea, u.getEnterprise().getId(), teamId);
            mav.addObject("size", usersSize);
            mav.addObject("currentPage", usersCurrentPage);
            mav.addObject("usersTotalSize", Paginator.computePaginatorTotalSize(totalUsers, usersSize));
            mav.addObject("userArea", userArea);
            mav.addObject("ascendent", asc);
            mav.addObject("users", users);
        }

        return mav;
    }





}
