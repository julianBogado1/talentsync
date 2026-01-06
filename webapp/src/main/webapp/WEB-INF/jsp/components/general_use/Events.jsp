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
    <c:choose>
        <c:when test="${not empty events}">
            <div class="event-list">
                <c:forEach var="event" items="${events}">
                    <div class="event-item">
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
            <div style="padding: 2rem;">
                <div class="pagination-container">
                    <jsp:include page="../pagination_item.jsp">
                        <jsp:param name="total_pages" value="${eventsTotalSize}"/>
                        <jsp:param name="item_per_page" value="${eventsSize}"/>
                        <jsp:param name="current_page" value="${eventsPage}"/>
                        <jsp:param name="offset" value="eventsPage"/>
                        <jsp:param name="size" value="eventsSize"/>
                    </jsp:include>
                </div>
            </div>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <spring:message code="home.joinevents" htmlEscape="true"/>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
