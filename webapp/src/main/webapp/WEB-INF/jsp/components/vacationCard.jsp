<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/vacationCard.css"/>"/>
</head>
<body>
<div class="card vacation-card">
    <div class="vacation-list">
        <c:choose>
            <c:when test="${not empty currentUserVacationsList}">
                <c:forEach var="vacation" items="${currentUserVacationsList}">
                    <div class="vacation-item">
                        <div class ="vacation-days">
                            <div class="days-number"><c:out value="${vacation.durationInDays}" escapeXml="true"/></div>
                            <div class="days-word"><spring:message code="calendar.days" /></div>
                        </div>

                        <div class="vacation-dates-date">
                            <div class="event-info">
                                <div class="event-day"><c:out value="${vacation.span}" escapeXml="true"/></div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <div class="empty-state">
                    <spring:message code="vacation.card.empty" htmlEscape="true"/>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>
