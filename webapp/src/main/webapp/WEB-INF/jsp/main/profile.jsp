<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page import="ar.edu.itba.paw.models.VacationState" %>

<%@ page import="java.util.*" %>

<html>
<head>
    <title><spring:message code="profile.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/profilepage.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/table.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/dashboardEvents.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
    <link rel="stylesheet" href="<c:url value="/resources/css/modals/tabs.css"/>"/>
    <script src="<c:url value="/resources/js/modals/tabs.js"/>"></script>
    <style>

    </style>
</head>
<body>
<main>
    <div class="content">
        <h1 class="profile-title"><spring:message code="profile.title" htmlEscape="true" javaScriptEscape="true"/></h1>
        <hr>
<!---------------------------------------------------------------------------------------- Profile Header ------------->
        <jsp:include page="../components/profile/profileHeader.jsp">
            <jsp:param name="user" value="${param.user}"/>
        </jsp:include>
<!---------------------------------------------------------------------------------------- Tables-------- ------------->
        <div class="tabs-container">
            <div class="tabs">
                <button class="tab-btn active" data-tab="vacations"><spring:message code="profile.vacationDates" htmlEscape="true" javaScriptEscape="true"/></button>
                <button class="tab-btn" data-tab="events"><spring:message code="profile.events.attending" htmlEscape="true" javaScriptEscape="true"/></button>
                <button class="tab-btn" data-tab="reservations"><spring:message code="profile.reservedRooms" htmlEscape="true" javaScriptEscape="true"/></button>
                <button class="tab-btn" data-tab="teams"><spring:message code="enterpriseDashboard.teams" htmlEscape="true" javaScriptEscape="true"/></button>
            </div>
            <!-- Tab Content -->
            <div class="tab-content">
                <!-- Vacations Tab -->
                <div id="vacations" class="tab-pane active">
                    <c:choose>
                        <c:when test="${not empty vacations}">
                            <table class="table">
                                <thead>
                                <tr>
                                    <th><spring:message code="profile.table.from" htmlEscape="true" javaScriptEscape="true"/></th>
                                    <th><spring:message code="profile.table.to" htmlEscape="true" javaScriptEscape="true"/></th>
                                    <th><spring:message code="profile.table.days" htmlEscape="true" javaScriptEscape="true"/></th>
                                    <th><spring:message code="profile.table.state" htmlEscape="true" javaScriptEscape="true"/></th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="vac" items="${vacations}">
                                    <tr>
                                        <td><c:out value="${vac.fromDateFormatted}"/></td>
                                        <td><c:out value="${vac.toDateFormatted}"/></td>
                                        <td><spring:message code="profile.table.daysLeft" arguments="${vac.durationInDays}" htmlEscape="true" javaScriptEscape="true"/></td>
                                        <c:if test="${vac.vacationState == VacationState.PENDING}">
                                            <td><spring:message code="profile.table.state.pending" htmlEscape="true" javaScriptEscape="true"/></td>
                                        </c:if>
                                        <c:if test="${vac.vacationState == VacationState.ACCEPTED}">
                                            <td><spring:message code="profile.table.state.accepted" htmlEscape="true" javaScriptEscape="true"/></td>
                                        </c:if>
                                        <c:if test="${vac.vacationState == VacationState.REJECTED}">
                                            <td><spring:message code="profile.table.state.denied" htmlEscape="true" javaScriptEscape="true"/></td>
                                        </c:if>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                            <div class="pagination-container">
                                <jsp:include page="../components/pagination_item.jsp">
                                    <jsp:param name="total_pages" value="${vacationsTotalSize}"/>
                                    <jsp:param name="item_per_page" value="${vacationSize}"/>
                                    <jsp:param name="current_page" value="${vacationCurrentPage}"/>
                                    <jsp:param name="offset" value="vacationPage"/>
                                    <jsp:param name="size" value="vacationSize"/>
                                </jsp:include>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <p class="no-data-message"><spring:message code="profile.novacations"/></p>
                        </c:otherwise>
                    </c:choose>
                </div>

                <!-- Events Tab -->
                <div id="events" class="tab-pane">
                    <jsp:include page="../components/general_use/Events.jsp">
                        <jsp:param name="currentUserVacationsList" value="${events}"/>
                        <jsp:param name="user_id" value="${user_id}"/>
                        <jsp:param name="eventsTotalSize" value="${eventsTotalSize}"/>
                        <jsp:param name="eventsSize" value="${eventsSize}"/>
                        <jsp:param name="eventsPage" value="${eventsPage}"/>
                        <jsp:param name="eventsPage" value="eventsPage"/>
                        <jsp:param name="eventsSize" value="eventsSize"/>
                    </jsp:include>
                </div>

                <!-- Reservations Tab - Now handled exactly like vacations -->
                <div id="reservations" class="tab-pane">
                    <c:choose>
                        <c:when test="${not empty reservations}">
                            <table class="table">
                                <thead>
                                <tr>
                                    <th><spring:message code="room.name" /></th>
                                    <th><spring:message code="room.from" /></th>
                                    <th><spring:message code="room.to" /></th>

                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="res" items="${reservations}">
                                    <tr>
                                        <td><c:out value="${res.name}" escapeXml="true"/></td>
                                        <td><fmt:formatDate value="${res.timeFromDate}" pattern="MMMM d, yyyy HH:mm" /></td>
                                        <td><fmt:formatDate value="${res.timeToDate}" pattern="MMMM d, yyyy HH:mm" /></td>
                                        <td>
                                            <c:url var="deleteReservationUrl" value="/user/profile/deletereservation">
                                            </c:url>
                                            <form:form action="${deleteReservationUrl}" method="post" modelAttribute="deleteReservationForm" style="display:inline;">
                                                <form:hidden path="reservationId" value="${res.id}" />
                                                <button type="submit" class="icon-button" title="<spring:message code="reservation.delete" />">
                                                    <!-- Ícono de tacho de basura -->
                                                    <svg xmlns="http://www.w3.org/2000/svg"
                                                         fill="none" viewBox="0 0 24 24"
                                                         stroke-width="1.5" stroke="currentColor"
                                                         class="trash-icon">
                                                        <path stroke-linecap="round" stroke-linejoin="round"
                                                              d="M6 18L6 9M10 18L10 9M14 18L14 9M18 6L6 6M19.5 6L4.5 6M9 6V4.5A1.5 1.5 0 0110.5 3h3A1.5 1.5 0 0115 4.5V6" />
                                                    </svg>
                                                </button>
                                            </form:form>
                                        </td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                            <div class="pagination-container">
                                <jsp:include page="../components/pagination_item.jsp">
                                    <jsp:param name="total_pages" value="${reservedRoomsTotalSize}"/>
                                    <jsp:param name="item_per_page" value="${reservedRoomsLimit}"/>
                                    <jsp:param name="current_page" value="${reservedRoomsCurrentPage}"/>
                                    <jsp:param name="offset" value="reservedRoomsPage"/>
                                    <jsp:param name="size" value="reservedRoomsSize"/>
                                </jsp:include>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <p class="no-data-message"><spring:message code="room.noReservations" /></p>
                        </c:otherwise>
                    </c:choose>
                </div>

                <!-- Teams Tab -->
                <div id="teams" class="tab-pane">
                    <div class="teams-content">
                        <jsp:include page="../components/profile/userTeamList.jsp" />
                    </div>
                    <div class="pagination-container">
                        <jsp:include page="../components/pagination_item.jsp">
                            <jsp:param name="total_pages" value="${teamsTotalSize}"/>
                            <jsp:param name="item_per_page" value="${teamsLimit}"/>
                            <jsp:param name="current_page" value="${teamsCurrentPage}"/>
                            <jsp:param name="offset" value="teamsPage"/>
                            <jsp:param name="size" value="teamsSize"/>
                        </jsp:include>
                    </div>
                </div>
            </div>
        </div>
    </div>
</main>
</body>
</html>
