<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/birthday.css"/>"/>
    <script src="<c:url value="/resources/js/modals/birthdays.js"/>"></script>

</head>
<body>
<div class="card birthday-card">
    <div class="card-header">
        <h2 class="card-title"><spring:message code="dashboard.birthday.title" htmlEscape="true"/></h2>
        <c:if test="${birthdayList.size() > 1}">
        <a href="javascript:void(0)" class="card-action" onclick="openBirthdayModal()">
                <spring:message code="dashboard.reservations.view" htmlEscape="true" />
        </a>
        </c:if>
    </div>
    <c:if test="${not empty nextBirthday}">
        <img src="<c:url value='/resources/images/birthday_empty.png' />" class="birthday-img" />
        <h3 class="birthday-name"><c:out value="${nextBirthday.username}" escapeXml="true"/></h3>
        <div class="birthday-date"><c:out value="${nextBirthday.nextBirthday}" escapeXml="true"/></div>
        <div class="birthday-countdown"><spring:message code="dashboard.birthday.in" arguments='<${nextBirthday.countdown}' htmlEscape="true"/></div>
    </c:if>
    <c:if test="${empty nextBirthday}">
        <div class="birthday-avatar">
            <img src="<c:url value='/resources/images/birthday_empty.png' />" class="birthday-img" />
        </div>
        <p><spring:message code="dashboard.birthday.empty" htmlEscape="true"/></p>
    </c:if>
</div>

<div id="birthdayModal" class="birthday-modal">
    <div class="birthday-modal-content">
        <span class="close-modal" onclick="closeBirthdayModal()">&times;</span>

        <h2 class="modal-title"><spring:message code="dashboard.birthday.title" htmlEscape="true"/></h2>

        <div class="birthday-carousel">
            <button class="carousel-arrow prev" onclick="changeSlide(-1)">&#10094;</button>

            <div class="carousel-container">
                <c:forEach items="${birthdayList}" var="birthday" varStatus="status">
                    <div class="carousel-slide" data-index="${status.index}">
                        <img src="<c:url value='/resources/images/birthday_empty.png' />" class="birthday-img" />
                        <h3 class="birthday-name"><c:out value="${birthday.username}" escapeXml="true"/></h3>
                        <div class="birthday-date"><c:out value="${birthday.nextBirthday}" escapeXml="true"/></div>
                        <div class="birthday-countdown"><spring:message code="dashboard.birthday.in" arguments='<${birthday.countdown}' htmlEscape="true"/></div>
                    </div>
                </c:forEach>
            </div>

            <button class="carousel-arrow next" onclick="changeSlide(1)">&#10095;</button>
        </div>

        <div class="carousel-dots">
            <c:forEach items="${birthdayList}" var="birthday" varStatus="status">
                <span class="dot" onclick="goToSlide(${status.index})"></span>
            </c:forEach>
        </div>
    </div>
</div>
</body>
</html>
