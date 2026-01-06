package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.form.AmenityForm;
import ar.edu.itba.paw.webapp.form.LoginForm;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ViewResolver;
import org.slf4j.Logger;

import javax.validation.Valid;

@Controller
public class MainController {

    private final ViewResolver viewResolver;
    private final UserService userService;

    private final Logger LOGGER = LoggerFactory.getLogger(MainController.class);

    @Autowired
    public MainController(@Qualifier("viewResolver")ViewResolver viewResolver, UserService us) {
        this.viewResolver = viewResolver;
        this.userService = us;
    }
    @RequestMapping(value="/", method = {RequestMethod.GET})
    public ModelAndView landingViewGet() {
        return new ModelAndView("main/landing");
    }

    @RequestMapping(value="/login", method = RequestMethod.GET)
    public ModelAndView landingLoginViewGet(@ModelAttribute("loginForm") final LoginForm loginForm) {
        return new ModelAndView("main/landing_login");
    }
    @RequestMapping(value="/login", method = RequestMethod.POST)
    public ModelAndView landingLoginViewGet(@Valid @ModelAttribute("loginForm") final LoginForm loginForm,final BindingResult errors) {
        if(errors.hasErrors()){
            return landingLoginViewGet(loginForm);
        }
        return new ModelAndView("main/landing_login");
    }
    @RequestMapping(value="/emailcheck", method = {RequestMethod.GET})
    public ModelAndView emailcheckViewGet() {
        return new ModelAndView("main/emailcheck");
    }
}
