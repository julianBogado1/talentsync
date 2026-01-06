<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <title>Events</title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/events.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
    <section>
        <div class="event-list-wrapper">
            <div>
                <h1 class="page-title"><spring:message code="event.title" htmlEscape="true" javaScriptEscape="true"/></h1>
                <c:if test="${eventsTotalSize>0}">
                    <div class="events-card">
                        <c:forEach items="${events}" var="eventParticipant">
                            <div>
                                <jsp:include page="../components/eventCard.jsp">
                                    <jsp:param name="eventTitle" value="${eventParticipant.event.title}"/>
                                    <jsp:param name="eventDescription" value="${eventParticipant.event.description}"/>
                                    <jsp:param name="roomName" value="${eventParticipant.event.room.name}"/>
                                    <jsp:param name="building" value="${eventParticipant.event.room.building}"/>
                                    <jsp:param name="floor" value="${eventParticipant.event.room.floor}"/>
                                    <jsp:param name="from" value="${eventParticipant.event.getFormattedFrom()}"/>
                                    <jsp:param name="to" value="${eventParticipant.event.getFormattedTo()}"/>
                                    <jsp:param name="eventId" value="${eventParticipant.getEvent().getId()}"/>
                                    <jsp:param name="userId" value="${userId}"/>
                                    <jsp:param name="attending" value="${eventParticipant.attending}"/>
                                    <jsp:param name="showJoin" value="true"/>
                                </jsp:include>
                            </div>
                        </c:forEach>
                    </div>
                    <div class="pagination-container">
                        <jsp:include page="../components/pagination_item.jsp">
                            <jsp:param name="total_pages" value="${eventsTotalSize}"/>
                            <jsp:param name="item_per_page" value="${size}"/>
                            <jsp:param name="current_page" value="${currentPage}"/>
                            <jsp:param name="offset" value="page"/>
                            <jsp:param name="size" value="size"/>
                        </jsp:include>
                    </div>
                </c:if>
                <c:if test="${eventsTotalSize<=0}">
                    <div class="empty-state">
                        <div class="empty-container">
                            <spring:message code="event.empty" htmlEscape="true" javaScriptEscape="true"/>
                            <c:if test="${isHR}">
                                <a class="join-button" href="<c:url value="/hr/create-event"/>">
                                    <spring:message code="header.events.create" javaScriptEscape="true" htmlEscape="true"/>
                                </a>
                            </c:if>
                        </div>
                    </div>
                </c:if>
            </div>
        </div>
    </section>
</body>
</html>
