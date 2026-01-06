<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="announcements.card.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/events.css"/>"/>
</head>
<body>
<div class="event-component">
    <div>
        <div class="card-location-wrapper">
        </div>
    </div>
    <div class="card-title-wrapper">
        <h2 class="event-title"><c:out value="${param.announcementTitle}" escapeXml="true"/></h2>
        <p class="event-description"><c:out value="${param.announcementDescription}" escapeXml="true"/></p>
    </div>
    <div class="card-logistic-wrapper">
        <p><c:out value="Date: ${param.date}" escapeXml="true"/></p>
    </div>
</div>
</body>
</html>
