<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <title><spring:message code="e.401" htmlEscape="true" javaScriptEscape="true"/></title>

    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="error-container">
    <h1><spring:message code="e.401" htmlEscape="true" javaScriptEscape="true"/></h1>
    <p><spring:message code="unauthorized.message"/></p>
    <p><spring:message code="error.help"/></p>
    <a class="submit-button" role="button" href="<c:url value='${redirect}'/>"><spring:message code="error.go_back"/></a>
</div>
</body>
</html>
