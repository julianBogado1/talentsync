<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/dashboardHeader.css"/>"/>
    <script src="<c:url value="/resources/js/pages/dashboard.js"/>"></script>
</head>
<body>
    <div class="dashboard-header">
        <div class = "greet-n-pic">
            <h1 class="greeting"><spring:message code="dashboard.header.hello" arguments='${param.username}' htmlEscape="true"/></h1>
            <img src="${pageContext.request.contextPath}/images/${user.getPhoto().getId()}" class="dashboard-img"/>
        </div>
        <div class="date-time" id="current-date-time"></div>
    </div>
</body>
</html>
