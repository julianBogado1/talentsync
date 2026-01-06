<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
  <title><spring:message code="enterprise.edit.title" arguments="${enterprise.name}" htmlEscape="true" javaScriptEscape="true"/></title>
  <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
  <link rel="stylesheet" href="<c:url value="/resources/css/pages/createUser.css"/>"/>
  <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
  <link rel="stylesheet" href="<c:url value="/resources/css/modules/button.css"/>"/>
  <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<main>
  <section class="editing-container">
    <br>
    <h1 class="title"><spring:message code="enterprise.edit.title" arguments="${enterprise.name}" htmlEscape="true" javaScriptEscape="true"/></h1>
    <hr>
    <div class="form-wrapper">
      <c:url value="/enterprise/edit_enterprise" var="submitUrl"/>
      <form:form modelAttribute="editEnterpriseForm" method="post" action="${submitUrl}" class="form">

        <div class="form-group">
          <form:label path="mission">
            <spring:message code="enterprise.edit.mission" htmlEscape="true" javaScriptEscape="true"/>
            <spring:message code='enterpise.placeholder' htmlEscape='true' javaScriptEscape='true' var="missionPlaceholder"/>
            <form:input path="mission" placeholder="${missionPlaceholder}" cssClass="form-input" cssErrorClass="form-input form-input-error"/>
          </form:label>
          <form:errors path="mission" cssClass="error" element="p"/>
        </div>
        <div class="form-group">
          <form:label path="values">
            <spring:message code="enterprise.edit.values" htmlEscape="true" javaScriptEscape="true"/>
            <form:input path="values" cssClass="form-input" cssErrorClass="form-input form-input-error"/>
          </form:label>
          <form:errors path="values" cssClass="error" element="p"/>
        </div>

        <div class="button-wrapper">
          <input type="submit" value="<spring:message code='enterprise.edit.submitButton' htmlEscape='true'/>" class="button"/>
        </div>

      </form:form>
    </div>
  </section>
</main>
</body>
</html>