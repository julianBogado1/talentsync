package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.Paginator;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.AnnouncementService;
import ar.edu.itba.paw.services.ImageService;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.AnnouncementForm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.io.IOException;


@Controller
public class AnnouncementController {

    private final AnnouncementService as;
    private final ImageService imageService;
    private final UserService userService;
    private static final Logger LOGGER = LoggerFactory.getLogger(AnnouncementController.class);


    @Autowired
    public AnnouncementController(AnnouncementService as, ImageService imageService, UserService userService) {
        this.as = as;
        this.imageService = imageService;
        this.userService = userService;
    }

    @RequestMapping(value = "/hr/create-announcement", method = {RequestMethod.GET})
    public ModelAndView createAnnouncementForm(@ModelAttribute("announcementForm") AnnouncementForm form, @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "announcements/create_announcement");
        mav.addObject("pageTitle", "announcement.create");
        mav.addObject("user", userService.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new));
        return mav;
    }

    @RequestMapping(value = "/hr/create-announcement", method = {RequestMethod.POST})
    public ModelAndView createAnnouncement(@Valid @ModelAttribute("announcementForm") final AnnouncementForm form,
                                    final BindingResult errors, HttpServletRequest request,
                                    @AuthenticationPrincipal AuthUser authUser) throws IOException {
      if(errors.hasErrors()){
          return createAnnouncementForm(form, authUser);
      }
        User user = userService.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        as.createAnnouncement(form.getTitle(), form.getDescription(),user, form.getPhoto().getBytes()); //safe retrieve validated in form
        return new ModelAndView("redirect:/user");
    }

    @RequestMapping(value="/announcements", method = RequestMethod.GET)
    public ModelAndView announcements(
            @ModelAttribute("announcementPaginator") Paginator paginator,
            @AuthenticationPrincipal AuthUser authUser
    ){
        int size = paginator.getLimit();
        long currentPage = paginator.getPage();
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        long userEnterpriseId = authUser.getEnterpriseId();
        mav.addObject("viewName", "announcements/announcements");
        mav.addObject("pageTitle", "announcement.title");
        mav.addObject("currentPage", currentPage);
        mav.addObject("size", size);
        mav.addObject("userId", authUser.getUserId());
        mav.addObject("announcements", as.findAll(userEnterpriseId, paginator));
        mav.addObject("announcementsTotalSize",  Paginator.computePaginatorTotalSize(as.findAllTotalSize(userEnterpriseId), size));
        User user = userService.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        mav.addObject("user", user);
        return mav;
    }

}
