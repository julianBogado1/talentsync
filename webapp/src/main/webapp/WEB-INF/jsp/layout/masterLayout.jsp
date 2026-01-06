<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="${pageTitle}" htmlEscape="true"/> </title>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/layout/layout.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="layout-container">
    <div class="sidebar">
        <jsp:include page="../components/sideBar.jsp"/>
    </div>
    <div class="main-content">
        <jsp:include page="../${viewName}.jsp"/>
    </div>
</div>

</body>
</html>