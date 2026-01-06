package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.Paginator;
import ar.edu.itba.paw.models.Room;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.*;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.*;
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
import java.util.List;

@Controller
public class RoomController {
    private ViewResolver viewResolver;
    private final RoomService roomService;
    private final ReservationService reservationService;
    private final UserService us;
    private final AmenityService as;
    private final EnterpriseService es;
    private final Logger LOGGER = LoggerFactory.getLogger(RoomController.class);

    @Autowired
    public RoomController(@Qualifier("viewResolver") ViewResolver viewResolver, UserService us, RoomService roomService, ReservationService reservationService, AmenityService as, EnterpriseService es) {
        this.viewResolver = viewResolver;
        this.roomService = roomService;
        this.reservationService = reservationService;
        this.us = us;
        this.as = as;
        this.es = es;
    }

    @RequestMapping(value="/hr/manage_rooms")
    public ModelAndView manageRooms(@AuthenticationPrincipal AuthUser authUser,
                                    @ModelAttribute("roomsPaginator") Paginator roomsPaginator) {
        int roomsSize = roomsPaginator.getLimit();
        int roomsPage = roomsPaginator.getOffset();
        long roomsCurrentPage = roomsPaginator.getPage();
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "rooms/manage_rooms");
        mav.addObject("pageTitle", "manageRooms.title");
        mav.addObject("rooms", roomService.findAll(authUser.getEnterpriseId(), roomsSize, roomsPage));
        mav.addObject("roomCurrentPage", roomsCurrentPage);
        mav.addObject("roomSize", roomsSize);
        mav.addObject("roomTotalSize", Paginator.computePaginatorTotalSize(roomService.getRoomsByEnterpriseAmount(authUser.getEnterpriseId()), roomsSize));
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        mav.addObject("user", user);
        return mav;
    }

    @RequestMapping(value="/hr/manage_rooms/remove", method = {RequestMethod.POST})
    public ModelAndView deleteRoom(@AuthenticationPrincipal AuthUser authUser, @RequestParam(value = "roomId", required = true) long roomId) {
        roomService.delete(roomId);
        return new ModelAndView("redirect:/hr/manage_rooms");
    }

    @RequestMapping(value="/hr/rooms/createroom", method = RequestMethod.GET)
    public ModelAndView createRoomForm(@ModelAttribute("roomForm") final RoomForm form, @ModelAttribute("amenityForm") final AmenityForm aform, @AuthenticationPrincipal AuthUser authUser){
        form.setEnterprise(authUser.getEnterpriseId());
        aform.setEnterpriseId(authUser.getEnterpriseId());
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "rooms/rooms_creation");
        mav.addObject("pageTitle", "room.creation.title");
        mav.addObject("amenities", as.findByEnterprise(authUser.getEnterpriseId()));
        mav.addObject("buildingList", roomService.findAllBuildings(authUser.getEnterpriseId()));
        mav.addObject("selectedAmenities", as.createEmptyAmenityList());
        mav.addObject("limit", as.findByEnterpriseTotalSize(authUser.getEnterpriseId()) < 50);
        mav.addObject("amenityForm", aform);
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        mav.addObject("user", user);
        return mav;
    }
    @RequestMapping(value="/hr/rooms/createroom", method = RequestMethod.POST)
    public ModelAndView createRoom(
                            @Valid @ModelAttribute("roomForm") final RoomForm form,
                            final BindingResult errors,
                            @RequestParam(value = "selectedAmenities", required = false) List<Long> selectedAmenities,
                            @ModelAttribute("amenityForm") final AmenityForm aform,
                            @AuthenticationPrincipal AuthUser authUser){
        if (errors.hasErrors()) {
            return createRoomForm(form,aform,authUser);
        }
        form.setEnterprise(authUser.getEnterpriseId());
        roomService.create(form.getEnterprise(), form.getBuilding(),form.getName(), form.getFloor(), form.getCapacity(), selectedAmenities);
        return new ModelAndView("redirect:/hr/manage_rooms");
    }
    @RequestMapping(value="/hr/amenities/add", method = RequestMethod.POST)
    public ModelAndView addAmenity(@Valid @ModelAttribute("amenityForm") final AmenityForm form,
                                   final BindingResult errors,
                                   @AuthenticationPrincipal AuthUser authUser) {
        final ModelAndView mav = new ModelAndView("redirect:/hr/rooms/createroom");
        as.createAmenity(form.getName(), form.getEnterpriseId());
        return mav;
    }

    @RequestMapping(value = "/user/rooms/findavailable", method = RequestMethod.GET)
    public ModelAndView findAvailableRooms(@ModelAttribute("reservationForm") final ReservationForm form,
                                           @Valid @ModelAttribute("searchForm") final SearchForm sform,
                                           final BindingResult errors,
                                           @RequestParam(value = "selectedAmenities", required = false) List<Long> selectedAmenities,
                                           @AuthenticationPrincipal AuthUser authUser,
                                           @ModelAttribute("findAvailableRoomsPaginator") Paginator paginator,
                                           HttpServletRequest request

    ){
        if (errors.hasErrors()) {
            return reserveRoomForm(form,selectedAmenities,sform,authUser);
        }
        int roomsSize = paginator.getLimit();
        int roomsPage = paginator.getOffset();
        long roomsCurrentPage = paginator.getPage();
        System.out.println("### Values: roomsSize: " + roomsSize + ", roomsPage: " + roomsPage + ", roomsCurrentPage: " + roomsCurrentPage + "totalsize: " + roomService.findAvailableRoomsTotalSize(authUser.getEnterpriseId(), sform.getBuilding(), sform.getFrom(), sform.getTo(), selectedAmenities));
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "rooms/rooms_reservation");
        mav.addObject("pageTitle", "reservation.title");
        long enterpriseId = authUser.getEnterpriseId();
        form.setEmail(authUser.getUsername());
        form.setEnterpriseId(enterpriseId);
        mav.addObject("reservationForm", form);
        mav.addObject("buildingList", roomService.findAllBuildings(enterpriseId));
        mav.addObject("timeFrom", form.getFrom());
        mav.addObject("timeTo", form.getTo());
        mav.addObject("searchForm", sform);
        mav.addObject("amenities", as.findByEnterprise(enterpriseId));
        mav.addObject("selectedAmenities", selectedAmenities);
        List<Room> availableRooms = roomService.findAvailableRooms(authUser.getEnterpriseId(), sform.getBuilding(), sform.getFrom(), sform.getTo(), selectedAmenities, roomsSize, roomsPage);

        mav.addObject("availableRooms", availableRooms);

        mav.addObject("roomsCurrentPage", roomsCurrentPage);
        mav.addObject("roomsSize", roomsSize);
        mav.addObject("roomsTotalSize", Paginator.computePaginatorTotalSize(roomService.findAvailableRoomsTotalSize(authUser.getEnterpriseId(), sform.getBuilding(), sform.getFrom(), sform.getTo(), selectedAmenities), roomsSize));
        mav.addObject("previousParams", reservationService.getPreviousParams(request.getQueryString()));

        mav.addObject("reservationData",reservationService.findMostReservationsInTheWeek(enterpriseId));
        mav.addObject("mostReservedRooms ",reservationService.findMostReservedRoomForWeekDay(enterpriseId));
        return mav;
    }

    @RequestMapping(value = "/user/rooms/makereservation", method = RequestMethod.GET)
    public ModelAndView reserveRoomForm(@ModelAttribute("reservationForm") final ReservationForm form,
                                        @RequestParam(value = "selectedAmenities", required = false) List<Long> selectedAmenities,
                                        @ModelAttribute("searchForm") final SearchForm sform,
                                        @AuthenticationPrincipal AuthUser authUser) {
        ModelAndView mav = new ModelAndView("layout/masterLayout");
        mav.addObject("viewName", "rooms/rooms_reservation");
        mav.addObject("pageTitle", "reservation.title");
        long enterpriseId = authUser.getEnterpriseId();
        form.setEmail(authUser.getUsername());
        form.setEnterpriseId(enterpriseId);
        mav.addObject("reservationForm", form);
        mav.addObject("buildingList", roomService.findAllBuildings(enterpriseId));
        mav.addObject("amenities", as.findByEnterprise(enterpriseId));
        mav.addObject("selectedAmenities", selectedAmenities);
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);
        mav.addObject("user", user);
        mav.addObject("reservationData",reservationService.findMostReservationsInTheWeek(enterpriseId));
        mav.addObject("mostReservedRooms",reservationService.findMostReservedRoomForWeekDay(enterpriseId));
        return mav;
    }
    @RequestMapping(value = "/user/rooms/makereservation", method = RequestMethod.POST)
    public ModelAndView reserveRoom(
            @Valid @ModelAttribute("reservationForm") final ReservationForm form,
            final BindingResult errors, @RequestParam(value = "selectedAmenities", required = false) List<Long> selectedAmenities,
            @ModelAttribute("searchForm") final SearchForm sform, @AuthenticationPrincipal AuthUser authUser) {
        if(errors.hasErrors()){
            return reserveRoomForm(form, selectedAmenities,sform,authUser);
        }
        long roomId = roomService.roomMatches(authUser.getEnterpriseId(), form.getBuilding(),form.getName(),form.getFloor()).get().getId(); //safe retrieve, validated in form
        reservationService.create(roomId, authUser.getUserId(), form.getFrom(),form.getTo());
        return new ModelAndView("redirect:/user/rooms/makereservation");
    }
    @RequestMapping(value = "/user/profile/deletereservation", method = RequestMethod.POST)
    public ModelAndView reserveRoom(@ModelAttribute("reservationForm") final deleteReservationForm form) {
        reservationService.delete(form.getReservationId());
        return new ModelAndView("redirect:/user/profile");
    }
}
