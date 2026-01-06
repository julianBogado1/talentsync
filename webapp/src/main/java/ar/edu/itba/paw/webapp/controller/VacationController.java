package ar.edu.itba.paw.webapp.controller;


import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.services.VacationService;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.VacationsForm;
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

import javax.validation.Valid;
import java.util.List;

@Controller
public class VacationController {
    private final ViewResolver viewResolver;
    private final VacationService vacationService;
    private final UserService userService;
    private final Logger LOGGER = LoggerFactory.getLogger(VacationController.class);

    @Autowired
    public VacationController(VacationService vs, @Qualifier("viewResolver") ViewResolver vr, UserService us){
        this.vacationService = vs;
        this.viewResolver = vr;
        this.userService = us;
    }

    // Request to process form
    @RequestMapping(value="/user/request_time_off", method = { RequestMethod.POST })
    public ModelAndView timeOff(@Valid @ModelAttribute("vacationsForm") final VacationsForm vacationsForm,
                                final BindingResult errors,
                                @ModelAttribute("timeOffPaginator") Paginator paginator,
                                @AuthenticationPrincipal AuthUser authUser){

        if(errors.hasErrors()){
            return timeOffForm(vacationsForm, paginator,authUser);
        }
        userService.createVacation(authUser.getUserId(), vacationsForm.getFromDate(), vacationsForm.getToDate());
        return new ModelAndView("redirect:/user/profile");
    }

    // Request to show form
    @RequestMapping(value="/user/request_time_off", method = { RequestMethod.GET })
    public ModelAndView timeOffForm(
            @ModelAttribute("vacationsForm") final VacationsForm vacationsForm,
            @ModelAttribute("timeOffPaginator") Paginator paginator,
            @AuthenticationPrincipal AuthUser authUser){
        int limit = paginator.getLimit();
        int offset = paginator.getOffset();
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "time_off/request_time_off");
        mav.addObject("pageTitle", "vacation.title");
        // For Pagination
        long totalCurrentUserVacations = vacationService.getAcceptedVacationsByUserIdQuantity(authUser.getUserId());
        User user = userService.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);

        mav.addObject("currentUserVacationsList", vacationService.getAcceptedVacationsByUserId(authUser.getUserId(), limit, offset));
        mav.addObject("items_per_page", limit);
        mav.addObject("total_pages", Paginator.computePaginatorTotalSize(totalCurrentUserVacations, limit));
        mav.addObject("current_page", paginator.getPage());
        mav.addObject("user", user);
        return mav;
    }

    @RequestMapping(value="/hr/manage_vacations", method = {RequestMethod.GET})
    public ModelAndView manageVacations(
            @ModelAttribute("manageVacationsRequestsPaginator") Paginator manageVacationsRequests,
            @ModelAttribute("manageVacationsUsersPaginator") Paginator manageVacationsUsers,
            @ModelAttribute("futureVacationsPaginator") Paginator manageFutureVacations,
            @AuthenticationPrincipal AuthUser authUser){

        int size = manageVacationsRequests.getLimit();
        int offsetRequests = manageVacationsRequests.getOffset();
        int offsetUsers = manageVacationsUsers.getOffset();
        long currentPageUsers = manageVacationsUsers.getPage();
        long currentPageRequests = manageVacationsRequests.getPage();
        long currentPageFutures = manageFutureVacations.getPage();
        int sizeFutures = manageFutureVacations.getLimit();
        long offsetFutures = manageFutureVacations.getOffset();

        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "time_off/manage_vacations");
        mav.addObject("pageTitle", "manage_vacations.title");
        User user = userService.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        long totalVacations = vacationService.getPendingVacationsQuantity(authUser.getEnterpriseId());
        long totalUsersOnVacation = userService.getUsersOnVacationQuantity(authUser.getEnterpriseId());


        mav.addObject("user_id", authUser.getUserId());
        mav.addObject("vacationsList", vacationService.getPendingVacations(authUser.getEnterpriseId(), size, offsetRequests));
        mav.addObject("usersOnVacationList", userService.findAllOnVacationUsers(authUser.getEnterpriseId(), size, offsetUsers));

        // Common Pagination
        mav.addObject("items_per_page", size);

        // For Pending Requests pagination
        mav.addObject("total_vacations_pages", Paginator.computePaginatorTotalSize(totalVacations, size));
        mav.addObject("current_page_requests", currentPageRequests);

        // For Users on Vacation pagination
        mav.addObject("total_users_on_vacation_pages", Paginator.computePaginatorTotalSize(totalUsersOnVacation, size));
        mav.addObject("current_page_users", currentPageUsers);
        mav.addObject("user", user);

        // For future vacations of the company
        List<VacationFromUser> futureVacations = vacationService.getFutureVacations(authUser.getEnterpriseId(), sizeFutures, offsetFutures);

        long totalFutureVacations = vacationService.getFutureVacationsQuantity(authUser.getEnterpriseId());

        mav.addObject("futureVacationsList", futureVacations);
        mav.addObject("total_future_vacations_pages", Paginator.computePaginatorTotalSize(totalFutureVacations, sizeFutures));
        mav.addObject("current_page_futures", currentPageFutures);

        return mav;
    }

    @RequestMapping(value="/hr/manage_vacations/accept_request", method = {RequestMethod.POST})
    public ModelAndView accept_request(@RequestParam("vacationId") final long vacationId){
        Vacation vacation = vacationService.getVacationById(vacationId).get();
        userService.updateUserVacLeft(vacation.getUser(), vacation, VacationState.ACCEPTED);
        return new ModelAndView("redirect:/hr/manage_vacations");
    }

    @RequestMapping(value="/hr/manage_vacations/deny_request", method = {RequestMethod.POST})
    public ModelAndView denyRequest(@RequestParam("vacationId") final long vacationId){
        Vacation vacation = vacationService.getVacationById(vacationId).get();
        userService.updateUserVacLeft(vacation.getUser(), vacation, VacationState.REJECTED);
        return new ModelAndView("redirect:/hr/manage_vacations");
    }
}
