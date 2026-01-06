package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.EvaluationStats;
import ar.edu.itba.paw.models.Paginator;
import ar.edu.itba.paw.models.SelfEvaluation;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.*;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.SelfEvaluationNotCreatedException;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.SelfEvaluationForm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ViewResolver;

import javax.validation.Valid;
import java.util.List;

@Controller
public class SelfEvaluationController {

    private final ViewResolver viewResolver;
    private final SelfEvaluationService ses;
    private final UserService us;
    private static final Logger LOGGER = LoggerFactory.getLogger(SelfEvaluationController.class);


    public SelfEvaluationController(@Qualifier("viewResolver") ViewResolver viewResolver, SelfEvaluationService ses, UserService us) {
        this.viewResolver = viewResolver;
        this.ses = ses;
        this.us = us;
    }

    @RequestMapping(value = "/self_evaluation", method = RequestMethod.GET)
    public ModelAndView selfEvaluation(@ModelAttribute("selfEvaluationForm") final SelfEvaluationForm selfEvaluationForm,
                                       @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "self_evaluations/self_evaluations");
        mav.addObject("pageTitle", "header.selfeval");
        mav.addObject("user", us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new));
        return mav;
    }

    @RequestMapping(value = "/self_evaluation", method = RequestMethod.POST)
    public ModelAndView selfEvaluationForm(@Valid @ModelAttribute("selfEvaluationForm") final SelfEvaluationForm selfEvaluationForm,
                                           final BindingResult errors,
                                           @AuthenticationPrincipal AuthUser authUser) {
        if (errors.hasErrors()) {
            ModelAndView mav = new ModelAndView("layout/masterLayout");
            mav.addObject("viewName", "self_evaluations/self_evaluations");
            mav.addObject("pageTitle", "header.selfeval");
            mav.addObject("user", us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new));
            return mav;
        }


        LOGGER.info("### Self evaluation for user: {}", authUser.getUserId());

        User u = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        SelfEvaluation se = ses.create(u, selfEvaluationForm.getPerformanceScore(), selfEvaluationForm.getFocusScore(), selfEvaluationForm.getCommunicationScore(), selfEvaluationForm.getInitiativeScore(), selfEvaluationForm.getLearningScore(), selfEvaluationForm.getClimateScore())
                .orElseThrow(SelfEvaluationNotCreatedException::new);

        return new ModelAndView("redirect:/user");
    }


    @RequestMapping(value = "/hr/selfevaluations", method = RequestMethod.GET)
    public ModelAndView seeSelfEvaluations(@ModelAttribute("selfEvaluationPaginator") Paginator paginator,
                                           @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "self_evaluations/hr_self_evaluations");
        mav.addObject("pageTitle", "header.selfeval");
        mav.addObject("user", us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new));

        int selfEvaluationsSize = paginator.getLimit();
        int selfEvaluationsPage = paginator.getOffset();
        long selfEvaluationCurrentPage = paginator.getPage();

        List<EvaluationStats> se = ses.getAvgByTeamAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize);//getEvaluationsByEnterpriseId(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize);
        Integer totalSelfEvaluations = ses.getEvaluationCountByEnterpriseId(authUser.getEnterpriseId());
        // For the paginator
        mav.addObject("selfEvaluationsSize", selfEvaluationsSize);
        mav.addObject("selfEvaluationCurrentPage", selfEvaluationCurrentPage);
        mav.addObject("selfEvaluationsTotalSize", Paginator.computePaginatorTotalSize(totalSelfEvaluations, selfEvaluationsSize));
        mav.addObject("selfEvaluations", se);

        // Statistics, can also have a date range
        mav.addObject("stats", ses.getAvgByEnterpriseAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize));

        System.out.println("###TEAMEVS: ");
        for(EvaluationStats es: ses.getAvgByTeamAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize)){
            System.out.println( es.getTeamName() + " - " + es.getClimate() + " - " + es.getCommunication() + " - " + es.getFocus() + " - " + es.getInitiative() + " - " + es.getLearning() + " - " + es.getPerformance());
        }

        System.out.println("###ENTERPRISEEVS: ");
        for(EvaluationStats es: ses.getAvgByAreaAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize)){
            System.out.println( es.getUserArea() + " - " + es.getClimate() + " - " + es.getCommunication() + " - " + es.getFocus() + " - " + es.getInitiative() + " - " + es.getLearning() + " - " + es.getPerformance());
        }
        return mav;
    }

    @RequestMapping(value = "/hr/selfevaluations/area", method = RequestMethod.GET)
    public ModelAndView seeSelfEvaluationsArea(@ModelAttribute("selfEvaluationPaginator") Paginator paginator,
                                           @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "self_evaluations/hr_self_evaluations_area");
        mav.addObject("pageTitle", "header.selfeval");
        mav.addObject("user", us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new));

        int selfEvaluationsSize = paginator.getLimit();
        int selfEvaluationsPage = paginator.getOffset();
        long selfEvaluationCurrentPage = paginator.getPage();

        List<EvaluationStats> se = ses.getAvgByAreaAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize);//getEvaluationsByEnterpriseId(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize);
        Integer totalSelfEvaluations = ses.getEvaluationCountByEnterpriseId(authUser.getEnterpriseId());
        // For the paginator
        mav.addObject("selfEvaluationsSize", selfEvaluationsSize);
        mav.addObject("selfEvaluationCurrentPage", selfEvaluationCurrentPage);
        mav.addObject("selfEvaluationsTotalSize", Paginator.computePaginatorTotalSize(totalSelfEvaluations, selfEvaluationsSize));
        mav.addObject("selfEvaluations", se);

        // Statistics, can also have a date range
        mav.addObject("stats", ses.getAvgByEnterpriseAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize));

        System.out.println("###TEAMEVS: ");
        for(EvaluationStats es: ses.getAvgByTeamAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize)){
            System.out.println( es.getTeamName() + " - " + es.getClimate() + " - " + es.getCommunication() + " - " + es.getFocus() + " - " + es.getInitiative() + " - " + es.getLearning() + " - " + es.getPerformance());
        }

        System.out.println("###ENTERPRISEEVS: ");
        for(EvaluationStats es: ses.getAvgByAreaAllTime(authUser.getEnterpriseId(), selfEvaluationsPage, selfEvaluationsSize)){
            System.out.println( es.getUserArea() + " - " + es.getClimate() + " - " + es.getCommunication() + " - " + es.getFocus() + " - " + es.getInitiative() + " - " + es.getLearning() + " - " + es.getPerformance());
        }
        return mav;
    }

    @RequestMapping(value = "/hr/request_evaluations", method = RequestMethod.GET)
    public ModelAndView requestEvaluations(@AuthenticationPrincipal AuthUser authUser,
                                           @ModelAttribute("selfEvaluationPaginator") Paginator paginator) {

        us.requestEvaluations(authUser.getEnterpriseId());
        return seeSelfEvaluations(paginator, authUser);
    }

    @RequestMapping(value = "/hr/cancel_evaluations", method = RequestMethod.GET)
    public ModelAndView cancelEvaluations(@AuthenticationPrincipal AuthUser authUser,
                                          @ModelAttribute("selfEvaluationPaginator") Paginator paginator) {
        us.cancelEvaluations(authUser.getEnterpriseId());
        return seeSelfEvaluations(paginator, authUser);
    }






}
