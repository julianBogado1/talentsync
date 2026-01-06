<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/reservations.css"/>"/>
</head>
<body>
<div class="card reservations-card">
    <div class="card-header">
        <h2 class="card-title"><spring:message code="dashboard.reservations.today" htmlEscape="true"/></h2>
        <a href="<c:url value="/user/rooms/makereservation"/>" class="card-action"><spring:message code="dashboard.reservations.view" htmlEscape="true"/></a>
    </div>
    <c:choose>
        <c:when test="${not empty reservations}">
            <div class="reservation-list">
                <c:forEach var="reservation" items="${reservations}">
                    <div class="reservation-item">
                        <h3 class="reservation-title"><c:out value="${reservation.name}" escapeXml="true"/></h3>
                        <div class="reservation-time"><c:out value="${reservation.interval}" escapeXml="true"/></div>
                    </div>
                </c:forEach>
            </div>
            <div class="pagination-container">
                <jsp:include page="../pagination_item.jsp">
                    <jsp:param name="total_pages" value="${reservedRoomsTotalSize}"/>
                    <jsp:param name="item_per_page" value="${reservedRoomsSize}"/>
                    <jsp:param name="current_page" value="${reservedRoomsCurrentPage}"/>
                    <jsp:param name="previousParams" value="teamsSize=${teamsSize}&teamsPage=${teamsCurrentPage}&"/>
                    <jsp:param name="offset" value="reservedRoomsPage"/>
                    <jsp:param name="size" value="reservedRoomsSize"/>
                </jsp:include>
            </div>
        </c:when>
            <c:otherwise>
                <div class="empty-state">
                    <spring:message code="room.noReservations" htmlEscape="true"/>
                </div>
            </c:otherwise>
    </c:choose>
</div>
</body>
</html>
