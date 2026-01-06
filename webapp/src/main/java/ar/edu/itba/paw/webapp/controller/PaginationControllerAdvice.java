package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.Paginator;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@ControllerAdvice
public class PaginationControllerAdvice {

    @ModelAttribute("paginator")
    public Paginator paginator(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page,
            @RequestParam(value = "size", required = false, defaultValue = "3") int size) {
        return Paginator.validatePages(page, size);
    }

    // fixed
    @ModelAttribute("eventsPaginator")
    public Paginator eventsPaginator(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page,
            @RequestParam(value = "size", required = false, defaultValue = "10") int size) {
        return Paginator.validatePages(page, size);

    }

    // fixed
    @ModelAttribute("announcementPaginator")
    public Paginator announcementPaginator(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page,
            @RequestParam(value = "size", required = false, defaultValue = "10") int size) {
        return Paginator.validatePages(page, size);

    }

    // fixed
    @ModelAttribute("userDashboardPaginator")
    public Paginator userDashboardPaginator(
            @RequestParam(value = "reservedRoomsSize", required = false, defaultValue = "3") int reservedRoomsSize,
            @RequestParam(value = "reservedRoomsPage", required = false, defaultValue = "1") int reservedRoomsPage) {
        return Paginator.validatePages(reservedRoomsPage, reservedRoomsSize);
    }

    // fixed
    @ModelAttribute("teamMemberPaginator")
    public Paginator teamMemberPaginator(
            @RequestParam(value = "userSize", required = false, defaultValue = "4") int userSize,
            @RequestParam(value = "userPage", required = false, defaultValue = "1") int userPage) {
        return Paginator.validatePages(userPage, userSize);
    }

    // fixed
    @ModelAttribute("userProfileEventsPaginator")
    public Paginator userProfileEvents(
            @RequestParam(value = "eventsSize", required = false, defaultValue = "3") int eventsSize,
            @RequestParam(value = "eventsPage", required = false, defaultValue = "1") int eventsPage) {
        return Paginator.validatePages(eventsPage, eventsSize);
    }

    // fixed
    @ModelAttribute("userProfileVacationsPaginator")
    public Paginator userProfileVacations(
            @RequestParam(value = "vacationSize", required = false, defaultValue = "5") int vacationSize,
            @RequestParam(value = "vacationPage", required = false, defaultValue = "1") int vacationPage) {
        return Paginator.validatePages(vacationPage, vacationSize);
    }

    // fixed
    @ModelAttribute("userProfileReservationsPaginator")
    public Paginator userProfileReservations(
            @RequestParam(value = "reservedRoomsSize", required = false, defaultValue = "5") int reservedRoomsSize,
            @RequestParam(value = "reservedRoomsPage", required = false, defaultValue = "1") int reservedRoomsPage) {
        return Paginator.validatePages(reservedRoomsPage, reservedRoomsSize);
    }

    // fixed
    @ModelAttribute("userProfileTeamsPaginator")
    public Paginator userProfileTeamsPaginator(
            @RequestParam(value = "teamsSize", required = false, defaultValue = "3") int teamsSize,
            @RequestParam(value = "teamsPage", required = false, defaultValue = "1") int teamsPage) {
        return Paginator.validatePages(teamsPage, teamsSize);
    }

    // fixed
    @ModelAttribute("enterpriseDashboardUserPaginator")
    public Paginator userEnterpriseDashboard(
            @RequestParam(value = "userSize", required = false, defaultValue = "3") int userSize,
            @RequestParam(value = "userPage", required = false, defaultValue = "1") int userPage) {
        return Paginator.validatePages(userPage, userSize);
    }

    // fixed
    @ModelAttribute("enterpriseDashboardTeamPaginator")
    public Paginator teamEnterpriseDashboard(
            @RequestParam(value = "teamsSize", required = false, defaultValue = "3") int teamSize,
            @RequestParam(value = "teamsPage", required = false, defaultValue = "1") int teamPage) {
        return Paginator.validatePages(teamPage, teamSize);
    }


    @ModelAttribute("findAvailableRoomsPaginator")
    public Paginator findAvailableRoomsPaginator(
            @RequestParam(value = "reservedRoomsSize", required = false, defaultValue = "3") int reservedRoomsSize,
            @RequestParam(value = "reservedRoomsPage", required = false, defaultValue = "1") int reservedRoomsPage) {
        return Paginator.validatePages(reservedRoomsPage, reservedRoomsSize);
    }

    // fixed
    @ModelAttribute("timeOffPaginator")
    public Paginator timeOffPaginator(
            @RequestParam(value = "size", required = false, defaultValue = "3") int size,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        return Paginator.validatePages(page, size);
    }

    // fixed
    @ModelAttribute("manageVacationsRequestsPaginator")
    public Paginator manageVacationsRequestsPaginator(
            @RequestParam(value = "pageRequest", required = false, defaultValue = "1") int pageRequest,
            @RequestParam(value = "sizeRequest", required = false, defaultValue = "3") int sizeRequest) {
        return Paginator.validatePages(pageRequest, sizeRequest);
    }

    // fixed
    @ModelAttribute("manageVacationsUsersPaginator")
    public Paginator manageVacationsUsersPaginator(
            @RequestParam(value = "pageUsers", required = false, defaultValue = "1") int pageUsers,
            @RequestParam(value = "sizeUsers", required = false, defaultValue = "3") int sizeUsers) {
        return Paginator.validatePages(pageUsers, sizeUsers);
    }

    // fixed
    @ModelAttribute("roomsPaginator")
    public Paginator roomsPaginator(
            @RequestParam(value = "roomPage", required = false, defaultValue = "1") int page,
            @RequestParam(value = "roomSize", required = false, defaultValue = "3") int size) {
        return Paginator.validatePages(page, size);

    }

    // fixed
    @ModelAttribute("searchUserPaginator")
    public Paginator searchUserPaginator(
            @RequestParam(value = "usersPage", required = false, defaultValue = "1") int usersPage,
            @RequestParam(value = "usersSize", required = false, defaultValue = "6") int usersSize) {
        return Paginator.validatePages(usersPage, usersSize);

    }

    // fixed ?
    @ModelAttribute("selfEvaluationPaginator")
    public Paginator selfEvaluationPaginator(
            @RequestParam(value = "selfEvaluationsPage", required = false, defaultValue = "1") int selfEvaluationsPage,
            @RequestParam(value = "selfEvaluationsSize", required = false, defaultValue = "5") int selfEvaluationsSize
    ) {
        return Paginator.validatePages(selfEvaluationsPage, selfEvaluationsSize);
    }

    @ModelAttribute("futureVacationsPaginator")
    public Paginator futureVacationsPaginator(
            @RequestParam(value = "pageFutures", required = false, defaultValue = "1") int futureVacationsPage,
            @RequestParam(value = "sizeFutures", required = false, defaultValue = "5") int futureVacationsSize
    ) {
        return Paginator.validatePages(futureVacationsPage, futureVacationsSize);
    }

}
