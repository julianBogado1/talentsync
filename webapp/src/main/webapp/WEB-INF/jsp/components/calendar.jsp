<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/calendar.css"/>"/>
    <link rel="" href="<c:url value="/resources/css/components/calendar.css"/>"/>
    <script src="<c:url value="/resources/js/components/calendar.js"/>"></script>
</head>
<body>
<div class="calendar">
    <div class="calendar-header">
        <button type="button" id="prevMonth">&lt;</button>
        <div id="currentMonth"></div>
        <button type="button" id="nextMonth">&gt;</button>
    </div>

    <div class="weekdays" id="weekdaysContainer">
        <div><spring:message code="calendar.weekday.0" /></div>
        <div><spring:message code="calendar.weekday.1" /></div>
        <div><spring:message code="calendar.weekday.2" /></div>
        <div><spring:message code="calendar.weekday.3" /></div>
        <div><spring:message code="calendar.weekday.4" /></div>
        <div><spring:message code="calendar.weekday.5" /></div>
        <div><spring:message code="calendar.weekday.6" /></div>
    </div>

    <div class="days" id="calendarDays"></div>
</div>

<script>
    window.calendarMessages = {
        months: [
            '<spring:message code="calendar.month.0" />',
            '<spring:message code="calendar.month.1" />',
            '<spring:message code="calendar.month.2" />',
            '<spring:message code="calendar.month.3" />',
            '<spring:message code="calendar.month.4" />',
            '<spring:message code="calendar.month.5" />',
            '<spring:message code="calendar.month.6" />',
            '<spring:message code="calendar.month.7" />',
            '<spring:message code="calendar.month.8" />',
            '<spring:message code="calendar.month.9" />',
            '<spring:message code="calendar.month.10" />',
            '<spring:message code="calendar.month.11" />'
        ],
        today: '<spring:message code="calendar.today" />'
    };
</script>
</body>
</html>