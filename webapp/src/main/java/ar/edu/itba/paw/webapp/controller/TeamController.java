package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.services.EnterpriseService;
import ar.edu.itba.paw.services.TeamService;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.EnterpriseNotFoundException;
import ar.edu.itba.paw.webapp.exception.TeamDoesntExistException;
import ar.edu.itba.paw.webapp.exception.TeamNotCreatedException;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.CreateTeamForm;
import ar.edu.itba.paw.webapp.form.TeamMemberForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class TeamController {

    private final TeamService ts;
    private final UserService us;
    private final EnterpriseService es;

    @Autowired
    @Qualifier("basePath")
    private String basePath;

    @Autowired
    public TeamController(TeamService ts, UserService us, EnterpriseService es) {
        this.ts = ts;
        this.us = us;
        this.es = es;
    }

    @RequestMapping(value = "/manager/create_team", method = RequestMethod.GET)
    public ModelAndView createTeamForm(@ModelAttribute("createTeamForm") final CreateTeamForm createTeamForm,
                                   @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "teams/create_team");
        mav.addObject("pageTitle", "teamDashboard.create.title");
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        mav.addObject("user", user);
        return mav;
    }

    @RequestMapping(value = "/manager/create_team", method = RequestMethod.POST)
    public ModelAndView createTeam(@ModelAttribute("createTeamForm") final CreateTeamForm createTeamForm,
                                   final BindingResult errors,
                                   HttpServletRequest request,
                                   @AuthenticationPrincipal AuthUser authUser) {
        if (errors.hasErrors()) {
            return createTeamForm(createTeamForm, authUser);
        }

        User u = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        Team team = ts.createTeam(createTeamForm.getName(), createTeamForm.getDescription(), u.getEnterprise()).orElseThrow(TeamNotCreatedException::new);

        return new ModelAndView("redirect:/manager/team/" + team.getTeamId());
    }

    @RequestMapping(value = "/manager/team/{team_id}", method = RequestMethod.GET)
    public ModelAndView teamPage(@PathVariable("team_id") Long team_id,
                                 @AuthenticationPrincipal AuthUser authUser,
                                 @ModelAttribute("deleteTeamParticipantForm") TeamMemberForm dtpform,
                                 @ModelAttribute("teamMemberPaginator") Paginator paginator) {
        Team team = ts.getTeamById(team_id).orElseThrow(TeamDoesntExistException::new);
        long userSize = paginator.getLimit();
        long userPage = paginator.getOffset();
        long userCurrentPage= paginator.getPage();
        List<User> teamMembers = ts.teamParticipantsbyTeamId(team.getTeamId(),userSize,userPage);
        User user = us.findByEmail(authUser.getUsername()).orElseThrow(UserNotFoundException::new);
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("user", user);
        mav.addObject("viewName", "teams/team_dashboard");
        mav.addObject("pageTitle", "teamDashboard.title");
        mav.addObject("team", team);
        mav.addObject("teamParticipants",teamMembers);
        mav.addObject("teamId",team.getTeamId());
        mav.addObject("teamsTotalSize", Paginator.computePaginatorTotalSize(ts.teamParticipantsbyTeamIdTotalCount(team_id), (int) userSize));
        mav.addObject("teamsSize", userSize);
        mav.addObject("teamsCurrentPage", userCurrentPage);
        System.out.println("###SIZE TEAM: team members=" + teamMembers.size() +
                " userSize=" + userSize +
                " userPage=" + userPage +
                " userCurrentPage=" + userCurrentPage);
        return mav;
    }

    @RequestMapping(value = "/manager/teams", method = RequestMethod.GET)
    public ModelAndView teams(@ModelAttribute("userDashboardPaginator") Paginator paginator,
                              @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        long teamsSize = paginator.getOffset();
        long teamsPage = paginator.getLimit();

        User u = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        List<Team> teams = ts.getTeamsByEnterprise(u.getEnterprise(), teamsSize, teamsPage);

        mav.addObject("teams", teams);
        mav.addObject("teamsTotalSize", Paginator.computePaginatorTotalSize(ts.teamsByEnterpriseTotalSize(u.getEnterprise()), (int) teamsSize));
        mav.addObject("teamsSize", teams);
        mav.addObject("teamsPage", teamsPage);

        return mav;
    }


    @RequestMapping(value = "/manager/team/{team_id}/add_member", method = RequestMethod.GET)
    public ModelAndView teamMemberForm(@PathVariable("team_id") Long team_id,
                                       @ModelAttribute("TeamMemberForm") TeamMemberForm form,
                                       @AuthenticationPrincipal AuthUser authUser,
                                       @ModelAttribute("teamMemberPaginator") Paginator paginator,
                                       @RequestParam(value = "tag", required = false) UserArea userArea,
                                       @RequestParam(name = "asc", required = false) Boolean asc) {

        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "teams/add_team_member");
        mav.addObject("pageTitle", "teamDashboard.title");
        mav.addObject("tagsList", UserArea.values());
        mav.addObject("teamId", team_id);
        User user = us.findByEmail(authUser.getUsername()).orElseThrow(UserNotFoundException::new);
        mav.addObject("user", user);

        int teamsSize = paginator.getLimit();
        int teamsPage = paginator.getOffset();
        long teamsCurrentPage = paginator.getPage();
        Enterprise enterprise = es.findById(authUser.getEnterpriseId()).orElseThrow(EnterpriseNotFoundException::new);

        if (asc != null && userArea != null) {
            List<User> users = ts.nonTeamParticipantsByTeamIdFiltered(team_id, authUser.getEnterpriseId(), userArea, asc, teamsSize, teamsPage);
            int totalSize = ts.findAllNonTeamParticipantsByTeamIdFiltered(team_id, enterprise.getId(), userArea);
            mav.addObject("users", users );
            mav.addObject("teamMembersCurrentPage", teamsCurrentPage);
            mav.addObject("teamMembersSize", teamsSize);
            mav.addObject("userTotalSize", Paginator.computePaginatorTotalSize(totalSize,teamsSize));
        } else {
            List<User> users = ts.nonTeamParticipantsByTeamIdFiltered(team_id, authUser.getEnterpriseId(), UserArea.ALL, true, teamsSize, teamsPage);
            int totalSize = ts.findAllNonTeamParticipantsByTeamIdFiltered(team_id, enterprise.getId(), UserArea.ALL);
            mav.addObject("users", users );
            mav.addObject("teamMembersCurrentPage", teamsCurrentPage);
            mav.addObject("teamMembersSize", teamsSize);
            mav.addObject("userTotalSize", Paginator.computePaginatorTotalSize(totalSize,teamsSize));
        }
        return mav;
    }
    @RequestMapping(value = "/manager/team/add_member", method = RequestMethod.POST)
    public ModelAndView teamMember(@ModelAttribute("TeamMemberForm") TeamMemberForm form, final BindingResult errors, @AuthenticationPrincipal AuthUser authUser, @ModelAttribute("teamMemberPaginator") Paginator paginator,
                                   @RequestParam(value = "tag", required = false) UserArea userArea,
                                   @RequestParam(name = "asc", required = false) Boolean asc) {
        if(errors.hasErrors()){
            return teamMemberForm(form.getTeamId(),form,authUser,paginator, userArea, asc);
        }
        ts.addUser(form.getTeamId(), form.getUserId());
        return new ModelAndView("redirect:/manager/team/" + form.getTeamId());
    }

    @RequestMapping(value = "/manager/team/{team_id}/delete_member", method = RequestMethod.POST)
    public ModelAndView deleteTeamMember(@PathVariable("team_id") Long team_id,
                                       @ModelAttribute("deleteTeamParticipantForm") TeamMemberForm form) {
        ts.removeUser(form.getTeamId(),form.getUserId());
        return new ModelAndView("redirect:/manager/team/" + form.getTeamId());
    }

    @RequestMapping(value = "/manager/team/{team_id}/delete", method = RequestMethod.POST)
    public ModelAndView teamDelete(@PathVariable("team_id") Long team_id) {
        ts.deleteTeam(team_id);
        return new ModelAndView("redirect:/enterprise/dashboard");
    }
}
