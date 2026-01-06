package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.ContextLoader;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ViewResolver;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;
import java.util.Date;

@ControllerAdvice
@Controller
public class ErrorControllerAdvice {

    private ViewResolver viewResolver;

    @Autowired
    public ErrorControllerAdvice(@Qualifier("viewResolver") ViewResolver viewResolver ) {
        this.viewResolver = viewResolver;
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(code = HttpStatus.NOT_FOUND)
    public ModelAndView handleUserNotFoundException() {
        return new ModelAndView("errors/404");
    }

    @ExceptionHandler(UserNotCreatedException.class)
    public ModelAndView handleUserNotCreatedException(){
        return new ModelAndView("main/register");
    }

    @ExceptionHandler(EventNotFoundException.class)
    @ResponseStatus(code = HttpStatus.NOT_FOUND)
    public ModelAndView handleEventNotFoundException() {
        return new ModelAndView("errors/404");
    }

    @ExceptionHandler(EnterpriseNotFoundException.class)
    @ResponseStatus(code = HttpStatus.NOT_FOUND)
    public ModelAndView handleEnterpriseNotFoundException() {
        return new ModelAndView("errors/404");
    }

    @RequestMapping("/403")
    @ResponseStatus(code = HttpStatus.FORBIDDEN)
    public ModelAndView handle403( HttpServletRequest request ) {
        ModelAndView mav = new ModelAndView("errors/403");
        String referer = request.getHeader("Referer");
        mav.addObject("previousPage", referer != null ? referer : request.getContextPath());
        return mav;
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ModelAndView handleInvalidTokenException(){
        ModelAndView mav = new ModelAndView("errors/401");
        mav.addObject("message", "Invalid token");
        mav.addObject("redirect", "/");
        return mav;
    }

    @RequestMapping("/401")
    @ResponseStatus(code = HttpStatus.UNAUTHORIZED)
    public ModelAndView handle401(HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("errors/401");
        String referer = request.getHeader("Referer");
        mav.addObject("redirect", referer != null ? referer : request.getContextPath());
        return mav;
    }

    @RequestMapping("/404")
    @ResponseStatus(code = HttpStatus.NOT_FOUND)
    public ModelAndView handle404(HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("errors/404");
        String referer = request.getHeader("Referer");
        mav.addObject("previousPage", referer != null ? referer : request.getContextPath());
        return mav;
    }

    @RequestMapping("/500")
    @ResponseStatus(code = HttpStatus.INTERNAL_SERVER_ERROR)
    public ModelAndView handle500(HttpServletRequest request, @AuthenticationPrincipal AuthUser authUser
    ) {
        Throwable exception = (Throwable) request.getAttribute("javax.servlet.error.exception");
        ModelAndView mav = new ModelAndView("errors/500");
        String referer = request.getHeader("Referer");
        mav.addObject("previousPage", referer != null ? referer : "/user");
        mav.addObject("role", authUser.getRole());
        mav.addObject(exception);
        mav.addObject("timestamp", new Date(System.currentTimeMillis()));
        return mav;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @RequestMapping("/400")
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ModelAndView handle400(HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("errors/400");
        String referer = request.getHeader("Referer");
        mav.addObject("previousPage", referer != null ? referer : "/user");
        return mav;
    }
}
