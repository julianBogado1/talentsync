<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/profile/profileHeader.css"/>"/>
</head>
<body>
<div class="profile-header">
    <img src="${pageContext.request.contextPath}/images/${user.getPhoto().getId()}" class="profile-img"/>
    <div class="user-profile">
        <div class="profile-info">
            <h2><c:out value="${user.username}" escapeXml="true"/></h2>
            <h3><spring:message code="profile.header.area" htmlEscape="true" javaScriptEscape="true" arguments="${user.title}, ${user.userArea}" /></h3>
            <p><spring:message code="profile.header.bio" arguments="${user.bio}" javaScriptEscape="true" htmlEscape="true" /></p>
        </div>
    </div>
    <a href="${pageContext.request.contextPath}/settings" class="settings-link">
        <button class="settings-btn"><spring:message code="profile.settings" htmlEscape="true"/></button>
    </a>
</div>
</body>
</html>
