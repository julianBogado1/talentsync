<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>
        <spring:message code="statistics.card.title" htmlEscape="true" javaScriptEscape="true"/>
    </title>
    <link rel="stylesheet" href="<c:url value='/resources/css/components/roomStatistics.css' />"/>
    <script src="<c:url value='/resources/js/components/roomStatistics.js' />"></script>
</head>
<body>

<div class="stats-trigger" onclick="openModal()">
    <div class="question-icon">?</div>
    <div class="trigger-text">
        <div class="trigger-title">
            <spring:message code="statistics.card.questionTitle"/>
        </div>
        <div class="trigger-subtitle">
            <spring:message code="statistics.card.subtitle"/>
        </div>
        <div class="trigger-cta">
            <spring:message code="statistics.card.cta"/>
        </div>
    </div>
</div>

<div class="modal-overlay" id="modalOverlay" onclick="closeModal(event)">
    <div class="modal" onclick="event.stopPropagation()">
        <div class="modal-header">
            <h2 class="modal-title">
                <spring:message code="statistics.modal.title"/>
            </h2>
            <button class="close-button" onclick="closeModal()">&times;</button>
        </div>
        <div class="modal-content">

            <div class="chart-container">
                <h3 class="chart-title">
                    <spring:message code="statistics.chart.byDay"/>
                </h3>
                <div class="bar-chart" id="barChart"></div>
            </div>

            <div class="chart-container">
                <h3 class="chart-title">
                    <spring:message code="statistics.chart.mostReserved"/>
                </h3>
                <div class="rooms-grid" id="roomsGrid"></div>
            </div>

        </div>
    </div>
</div>
<div id="defaultDayLabels" style="display:none;">
    <div><spring:message code="calendar.weekday.1"/></div>
    <div><spring:message code="calendar.weekday.2"/></div>
    <div><spring:message code="calendar.weekday.3"/></div>
    <div><spring:message code="calendar.weekday.4"/></div>
    <div><spring:message code="calendar.weekday.5"/></div>
    <div><spring:message code="calendar.weekday.6"/></div>
    <div><spring:message code="calendar.weekday.0"/></div>
</div>
<script type="text/javascript">
    document.addEventListener('DOMContentLoaded', function() {
        // Get data from JSP/controller
        var reservationData = [
            <c:forEach var="count" items="${reservationData}" varStatus="status">
            ${count}<c:if test="${!status.last}">,</c:if>
            </c:forEach>
        ];

        console.log('Most Reserved Rooms:', mostReservedRooms);

        var mostReservedRooms = [
            <c:forEach var="room" items="${mostReservedRooms}" varStatus="status">
            <c:choose>
            <c:when test="${room != null}">
            {
                id: ${room.id},
                name: "${room.name}",
                building: "${room.building != null ? room.building : ''}",
                floor: ${room.floor},
                capacity: ${room.capacity}
            }
            </c:when>
            <c:otherwise>
            {
                id: null,
                name: "No reservations",
                building: "",
                floor: null,
                capacity: null
            }
            </c:otherwise>
            </c:choose><c:if test="${!status.last}">,</c:if>
            </c:forEach>
        ];

        // Debug: log the data
        console.log('Reservation Data:', reservationData);
        console.log('Most Reserved Rooms:', mostReservedRooms);

        // Set the data in the modal
        if (reservationData.length > 0 && mostReservedRooms.length > 0) {
            setReservationStats(reservationData, mostReservedRooms);
        } else {
            console.warn('No data available for statistics');
        }
    });
</script>
</body>
</html>