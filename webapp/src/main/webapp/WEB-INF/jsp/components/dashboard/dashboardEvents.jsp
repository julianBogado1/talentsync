<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/dashboardEvents.css"/>"/>
</head>
<body>
<div class="card events-card">
    <div class="card-header">
        <h2 class="card-title"><spring:message code="event.upcoming" htmlEscape="true" javaScriptEscape="true"/></h2>
        <a href="<c:url value='/events'/>" class="card-action"><spring:message code="event.viewall" htmlEscape="true" javaScriptEscape="true"/></a>
    </div>
<c:choose>
    <c:when test="${not empty events}">
        <div class="event-list">
            <c:forEach var="event" items="${events}">
                <div class="event-item">
                    <div class="event-data-wrapper">
                        <div class="event-date">
                            <div class="event-day"><c:out value="${event.day}" escapeXml="true"/></div>
                            <div class="event-month"><c:out value="${event.month}" escapeXml="true"/></div>
                        </div>
                        <div class="event-details">
                            <h3 class="event-title"><c:out value="${event.title}" escapeXml="true"/></h3>
                            <div class="event-info">
                                <span><c:out value="${event.room.name}" escapeXml="true"/></span>
                                <span><c:out value="${event.room.building}" escapeXml="true"/></span>
                            </div>
                            <div class="event-info">
                                <span><c:out value="${event.interval}" escapeXml="true"/></span>
                            </div>
                        </div>
                    </div>
                    <div class="event-button-wrapper">
                        <c:url value="/events/leave" var="leaveurl" >
                            <c:param name="eventId" value="${event.id}"/>
                            <c:param name="userId" value="${user_id}"/>
                        </c:url>
                        <form action="${leaveurl}" method="post" >
                            <button type="submit" class="leave-button"><spring:message code="event.leave" htmlEscape="true" javaScriptEscape="true"/></button>
                        </form>
                    </div>
                </div>
            </c:forEach>
        </div>
    </c:when>
    <c:otherwise>
        <div class="empty-state">
            <spring:message code="home.joinevents" htmlEscape="true" javaScriptEscape="true"/>
        </div>
    </c:otherwise>
</c:choose>
</div>
</body>
</html>