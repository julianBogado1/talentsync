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
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="login-container">
    <div class="login-left">
        <div class="login-content">
            <div class="logo-container">
                <img src="${pageContext.request.contextPath}/resources/images/logo.png" alt="Logo" class="logo">
            </div>

            <h1 class="login-title"><spring:message code="login.title" htmlEscape="true" javaScriptEscape="true"/></h1>
            <p class="login-subtitle"><spring:message code="login.missedyou" htmlEscape="true" javaScriptEscape="true"/></p>

            <div class="login-form-container">
                <c:url value="/login" var="loginUrl" />

                <form:form modelAttribute="loginForm" action="${loginUrl}" method="post" enctype="application/x-www-form-urlencoded" class="login-form">
                    <c:if test="${param.error}">
                        <div class="error"><spring:message htmlEscape="true" code="login.error.badCredentials"/></div>
                    </c:if>

                    <div class="form-group">
                        <form:label path="userEmail" class="form-label">
                            <spring:message code="login.email" htmlEscape="true" javaScriptEscape="true"/>
                        </form:label>
                        <form:input path="userEmail" class="form-input" id="userEmail" name="userEmail" type="text" placeholder="Email" cssErrorClass="form-input form-input-error"/>
                        <form:errors path="userEmail" cssClass="error" element="p"/>
                    </div>

                    <div class="form-group">
                        <form:label path="userPassword" class="form-label">
                            <spring:message code="login.password" htmlEscape="true" javaScriptEscape="true"/>
                        </form:label>
                        <spring:message code="login.password.placeholder" htmlEscape="true" javaScriptEscape="true" var="passwordPlaceholder"/>
                        <form:input path="userPassword" class="form-input" id="userPassword" name="userPassword" type="password" placeholder="${passwordPlaceholder}" cssErrorClass="form-input form-input-error"/>
                        <form:errors path="userPassword" cssClass="error" element="p"/>
                    </div>

                    <div class="form-group remember-me">
                        <label class="checkbox-container">
                            <input type="checkbox" name="rememberme">
                            <span class="checkmark"></span>
                            <span class="checkbox-label"><spring:message code="login.rememberme" htmlEscape="true" javaScriptEscape="true"/></span>
                        </label>
                    </div>

                    <div class="form-group">
                        <input type="submit" value="<spring:message code="login.submit" htmlEscape="true" javaScriptEscape="true"/>" class="button"/>
                    </div>
                </form:form>
            </div>

            <div class="register-link">
                <p><spring:message code="login.createEnterprise" htmlEscape="true" javaScriptEscape="true"/>
                    <a href="<c:url value="/create_enterprise"/>">
                        <spring:message code="clickme" htmlEscape="true" javaScriptEscape="true"/>
                    </a>
                </p>
            </div>
        </div>
    </div>

    <div class="login-right">
        <img src="${pageContext.request.contextPath}/resources/images/team_login.png" alt="Team" class="team-image">
    </div>
</div>
</body>
</html>
