<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ page import="java.io.PrintWriter" %>
<html>
<head>
  <title><spring:message code="e.500" htmlEscape="true" javaScriptEscape="true"/></title>

  <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
  <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
  <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
  <body>
    <div class="error-container">
      <img class="image-container" src="<c:url value="/resources/images/500.png"/>" alt="500 error"/>
      <p><spring:message code="server_error.message" htmlEscape="true" javaScriptEscape="true"/></p>
      <c:if test="${role} == 0">
        <div class="error-details">
          <h3><spring:message code="error.details.title"/></h3>
          <p><spring:message code="error.details.message" arguments="${pageContext.exception.message}"/></p>
          <p><spring:message code="error.details.time"  arguments="${timestamp}"/></p>
          <p><spring:message code="error.details.class" arguments="${pageContext.exception.className}"/></p>
          <p><spring:message code="error.details.url" arguments="${pageContext.errorData.requestURI}"/></p>
          <p><spring:message code="error.details.code_error" arguments="${pageContext.errorData.statusCode}"/></p>
        </div>
      </c:if>
      <p><spring:message code="error.help"/></p>
      <a class="submit-button" role="button" href="<c:url value="${previousPage}"/>"><spring:message code="error.go_back"/></a>
    </div>
  </body>
</html>