package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.services.*;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.EnterpriseAlreadyExistsException;
import ar.edu.itba.paw.webapp.exception.EnterpriseNotFoundException;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.EditEnterpriseForm;
import ar.edu.itba.paw.webapp.form.EnterpriseForm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ViewResolver;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Controller
public class EnterpriseController {

    private final ViewResolver viewResolver;
    private final EnterpriseService enterpriseService;
    private final UserService userService;
    private final TeamService ts;


    private final Logger LOGGER = LoggerFactory.getLogger(EnterpriseController.class);

    @Autowired
    public EnterpriseController(@Qualifier("viewResolver") ViewResolver viewResolver, EnterpriseService enterpriseService, RoomService roomService, UserService userService, TeamService ts) {
        this.viewResolver = viewResolver;
        this.enterpriseService = enterpriseService;
        this.userService = userService;
        this.ts = ts;
    }

    @RequestMapping(value="/enterprise/dashboard")
    public ModelAndView enterpriseDashboard(
            @ModelAttribute("enterpriseDashboardUserPaginator") Paginator enterpriseDashboardUserPaginator,
            @ModelAttribute("enterpriseDashboardTeamPaginator") Paginator enterpriseDashboardTeamPaginator,
            @AuthenticationPrincipal AuthUser authUser
    ) {
        int userSize = enterpriseDashboardUserPaginator.getLimit();
        int userPage = enterpriseDashboardUserPaginator.getOffset();
        long userCurrentPage = enterpriseDashboardUserPaginator.getPage();
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "enterprise/enterprise_dashboard");
        mav.addObject("pageTitle", "enterprise.title");
        Enterprise enterprise = enterpriseService.findById(authUser.getEnterpriseId()).orElseThrow(EnterpriseNotFoundException::new);
        User user = userService.findByEmail(authUser.getUsername()).orElseThrow(UserNotFoundException::new);
        List<User> users = userService.findAllUsersFromEnterprise(enterprise.getId(), userSize, userPage);
        Integer totalSize = userService.findAllByEnterpriseAmount(enterprise.getId());
        if ( totalSize == null){
            totalSize = 0;
        }
        long aaa = Paginator.computePaginatorTotalSize(totalSize,userSize);
        mav.addObject("enterprise", enterprise);
        mav.addObject("users", users );
        mav.addObject("employee_count", totalSize );
        mav.addObject("userCurrentPage", userCurrentPage);
        mav.addObject("userSize", userSize);
        mav.addObject("userTotalSize",Paginator.computePaginatorTotalSize(totalSize,userSize));
        mav.addObject("user", user);
        long teamsSize = enterpriseDashboardTeamPaginator.getLimit();
        long teamsPage = enterpriseDashboardTeamPaginator.getOffset();
        long teamsCurrentPage = enterpriseDashboardTeamPaginator.getPage();
        List<Team> teams = ts.getTeamsByEnterprise(enterprise, teamsSize, teamsPage);
        mav.addObject("teams", teams);
        mav.addObject("teamsTotalSize", Paginator.computePaginatorTotalSize(ts.teamsByEnterpriseTotalSize(enterprise), (int) teamsSize));
        mav.addObject("teamsSize", teamsSize);
        mav.addObject("teamsCurrentPage", teamsCurrentPage);
        return mav;
    }

    @RequestMapping(value="/create_enterprise", method = { RequestMethod.GET })
    public ModelAndView createEnterpriseForm(@ModelAttribute("createEnterpriseForm") final EnterpriseForm form) {
        return new ModelAndView("enterprise/create_enterprise");
    }

    @RequestMapping(value="/create_enterprise", method = { RequestMethod.POST })
    public ModelAndView createEnterprise(@Valid @ModelAttribute("createEnterpriseForm") final EnterpriseForm form,
                                         final BindingResult errors, HttpServletRequest request) throws IOException {
        if(errors.hasErrors()){
            return createEnterpriseForm(form);
        }

        final Enterprise enterprise = enterpriseService.createEnterprise(
                        form.getName(), form.getMission(), form.getValues(), form.getImage())
                .orElseThrow(EnterpriseAlreadyExistsException::new);
        return new ModelAndView("redirect:/create_user?email=" + URLEncoder.encode(form.getEmail(), StandardCharsets.UTF_8) +
                "&enterpriseId=" + enterprise.getId());
    }

    @RequestMapping(value="/enterprise/edit_enterprise", method = { RequestMethod.GET })
    public ModelAndView editEnterprise(@Valid @ModelAttribute("editEnterpriseForm") final EditEnterpriseForm form, @AuthenticationPrincipal AuthUser authUser
    ) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        Enterprise enterprise = enterpriseService.findById(authUser.getEnterpriseId()).orElseThrow(EnterpriseNotFoundException::new);
        mav.addObject("viewName", "enterprise/edit_enterprise");
        mav.addObject("pageTitle", "enterprise.title");
        form.setMission(enterprise.getMission());
        form.setValues(enterprise.getValues());
        mav.addObject("enterprise", enterprise);
        mav.addObject("user", authUser);
        return mav;
    }

    @RequestMapping(value="/enterprise/edit_enterprise", method = { RequestMethod.POST })
    public ModelAndView editEnterprise(@Valid @ModelAttribute("editEnterpriseForm") final EditEnterpriseForm form, BindingResult errors, @AuthenticationPrincipal AuthUser authUser
    ) {
        if (errors.hasErrors()){
            return editEnterprise(form, authUser);
        }

        enterpriseService.updateEnterprise(authUser.getEnterpriseId(), null, form.getMission(), form.getValues(), null, null);
        return new ModelAndView("redirect:/enterprise/dashboard");
    }

}
