<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <meta charset="UTF-8">
    <title>EventCard</title>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/events.css"/>"/>
</head>
<body>
    <div class="event-component">
        <div class="card-title-wrapper">
            <h2 class="event-title"><c:out value="${param.eventTitle}" escapeXml="true"/></h2>
            <p class="event-description"><c:out value="${param.eventDescription}" escapeXml="true"/></p>
        </div>
        <div>
            <div class="card-location-wrapper">
            <p><spring:message code="event.room.parameter" arguments="${param.roomName}" htmlEscape="true" javaScriptEscape="true"/></p>
            <p><spring:message code="event.floor.parameter" arguments="${param.floor}" htmlEscape="true" javaScriptEscape="true"/></p>
            <p><spring:message code="event.building.parameter" arguments="${param.building}" htmlEscape="true" javaScriptEscape="true"/></p>
            </div>
        </div>
        <div class="card-logistic-wrapper">
            <p><spring:message code="event.from.parameter" arguments="${param.from}" htmlEscape="true" javaScriptEscape="true"/></p>
            <p><spring:message code="event.to.parameter" arguments="${param.to}" htmlEscape="true" javaScriptEscape="true"/></p>
        </div>
        <c:if test="${param.showJoin}">
            <c:if test="${!param.attending}">
                <div>
                    <c:url value="/events/join" var="joinurl" >
                        <c:param name="eventId" value="${param.eventId}"/>
                        <c:param name="userId" value="${param.userId}"/>
                    </c:url>
                    <form action="${joinurl}" method="post" >
                        <button type="submit" class="join-button"><spring:message code="event.join" htmlEscape="true" javaScriptEscape="true"/></button>
                    </form>
                </div>
            </c:if>
            <c:if test="${param.attending}">
                <div>
                    <c:url value="/events/leave" var="leaveurl" >
                        <c:param name="eventId" value="${param.eventId}"/>
                        <c:param name="userId" value="${param.userId}"/>
                    </c:url>
                    <form action="${leaveurl}" method="post" >
                        <button type="submit" class="leave-button"><spring:message code="event.leave" htmlEscape="true" javaScriptEscape="true"/></button>
                    </form>
                </div>
            </c:if>
        </c:if>
    </div>

</body>
</html>
