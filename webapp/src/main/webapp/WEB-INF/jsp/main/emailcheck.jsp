<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title><spring:message code="header.brand" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/login.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/checkBox.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/formTextInputField.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/animations/transitions.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/emailcheck.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="login-container">
    <div class="login-left">
        <div class="login-content">
            <div class="email-confirmation">
                <div class="image-container">
                    <img src="${pageContext.request.contextPath}/resources/images/talentsyncemail.png" alt="Email sent confirmation" class="email-image">
                </div>
                <h2 class="email-title"><spring:message code="email.title"/></h2>
                <p class="email-message"><spring:message code="email.message"/></p>
                <p class="email-note"><spring:message code="email.note"/></p>
                <a href="<c:url value='/login' />" class="back-link"><spring:message code="email.back.link"/></a>
            </div>
        </div>
    </div>

    <div class="login-right">
        <img src="${pageContext.request.contextPath}/resources/images/team_login.png" alt="Team" class="team-image">
    </div>
</div>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        const emailImage = document.querySelector('.email-image');
        if (emailImage) {
            emailImage.style.opacity = '0';
            emailImage.style.transform = 'translateY(10px)';

            setTimeout(() => {
                emailImage.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
                emailImage.style.opacity = '1';
                emailImage.style.transform = 'translateY(0)';
            }, 300);
        }
    });
</script>
</body>
</html>
