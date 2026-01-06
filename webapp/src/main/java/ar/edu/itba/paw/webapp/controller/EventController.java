package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.Paginator;
import ar.edu.itba.paw.services.EventService;
import ar.edu.itba.paw.services.RoomService;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.EventForm;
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

@Controller
public class EventController {
    private ViewResolver viewResolver;
    private final EventService es;
    private final UserService us;
    private final RoomService rs;
    private final Logger LOGGER = LoggerFactory.getLogger(EventController.class);

    @Autowired
    public EventController(@Qualifier("viewResolver") ViewResolver viewResolver, EventService es, UserService us, RoomService rs) {
        this.viewResolver = viewResolver;
        this.es = es;
        this.us=us;
        this.rs=rs;
    }

    @RequestMapping(value = "/events", method = RequestMethod.GET)
    public ModelAndView events(
            @ModelAttribute("eventsPaginator") Paginator paginator,
            @AuthenticationPrincipal AuthUser authUser

    ){
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        int size = paginator.getLimit();
        int page = paginator.getOffset();
        long currentPage = paginator.getPage();
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "events/events");
        mav.addObject("pageTitle", "event.create");
        mav.addObject("currentPage", currentPage);
        mav.addObject("size", size);
        mav.addObject("userId", authUser.getUserId());
        mav.addObject("events", es.findAllByAttendingUser(user, size, page));
        mav.addObject("eventsTotalSize", Paginator.computePaginatorTotalSize(es.findAllByAttendingUserTotalSize(user), size));
        LOGGER.debug("Events: {}", es.findAllByAttendingUser(user, size, page));
        LOGGER.debug("Events total size: {}", es.findAllByAttendingUserTotalSize(user));

        mav.addObject("isHR", us.isHR(authUser.getAuthorities()));
        mav.addObject("user", user);
        return mav;
    }

    @RequestMapping(value = "/events/join", method = RequestMethod.POST)
    public ModelAndView join(
            @RequestParam(value = "eventId", required = true) long eventId,
            HttpServletRequest request,
            @AuthenticationPrincipal AuthUser authUser
    ){
        es.join(eventId, authUser.getUserId());
        return new ModelAndView("redirect:/user/profile");
    }
    @RequestMapping(value = "/events/leave", method = RequestMethod.POST)
    public ModelAndView leave(
            @RequestParam(value = "eventId", required = true) long eventId,
            HttpServletRequest request,
            @AuthenticationPrincipal AuthUser authUser
    ){
        es.leave(eventId, authUser.getUserId());
        return new ModelAndView("redirect:/user/profile");
    }

    @RequestMapping(value = "/hr/create-event", method = { RequestMethod.GET })
    public ModelAndView createEventForm(@ModelAttribute("eventForm") EventForm eventForm,
                                        @AuthenticationPrincipal AuthUser authUser){
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("eventForm", eventForm);
        mav.addObject("viewName", "events/event_creation");
        mav.addObject("pageTitle", "event.create");
//        mav.addObject("rooms", rs.findAll(authUser.getEnterpriseId(),5,10));
        mav.addObject("rooms", rs.findRooms(authUser.getEnterpriseId()));
        mav.addObject("user", us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new));
        return mav;
    }

    @RequestMapping(value = "/hr/create-event",  method = { RequestMethod.POST })
    public ModelAndView createEvent(@Valid @ModelAttribute("eventForm") final EventForm eventForm,
                                    final BindingResult errors,
                                    @AuthenticationPrincipal AuthUser authUser){
        if(errors.hasErrors()){
            return createEventForm(eventForm,authUser);
        }
        User user = us.findByEmail(authUser.getUsername()).orElseThrow(UserNotFoundException::new);
        es.create(eventForm.getRoomId(), user.getEnterprise().getId(), eventForm.getTitle(), eventForm.getDescription(), eventForm.getTimeFrom(), eventForm.getTimeTo());
        return new ModelAndView("redirect:/events");
    }
}
