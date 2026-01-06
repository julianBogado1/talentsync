<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>    <title><spring:message code="e.404" htmlEscape="true" javaScriptEscape="true"/></title>
    <title>404</title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
    <div class="error-container">
        <img class="image-container" src="<c:url value="/resources/images/404.png"/>" alt="404 error"/>
        <p><spring:message code="notFound.message" htmlEscape="true" javaScriptEscape="true"/></p>
        <p><spring:message code="error.help" htmlEscape="true" javaScriptEscape="true"/></p>
        <a class="submit-button" role="button" href="<c:url value="${previousPage}"/>"><spring:message code="error.go_back" htmlEscape="true" javaScriptEscape="true"/></a>
    </div>
</body>
</html>
