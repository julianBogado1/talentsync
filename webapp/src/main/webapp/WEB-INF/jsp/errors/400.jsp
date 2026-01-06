<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ page import="java.io.PrintWriter" %>
<html>
<head>
    <title><spring:message code="e.400" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="error-container">
    <img class="image-container" src="<c:url value="/resources/images/400.png"/>" alt="400 error"/>
    <p><spring:message code="server.error.message.400"/></p>
    <p><spring:message code="error.help"/></p>
    <a class="submit-button" role="button" href="<c:url value="${previousPage}"/>"><spring:message code="error.go_back"/></a>
</div>
</body>
</html>
