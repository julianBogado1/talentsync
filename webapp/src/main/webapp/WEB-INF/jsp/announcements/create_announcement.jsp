<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
  <meta charset="UTF-8">
  <title><spring:message code="announcement.create" htmlEscape="true" javaScriptEscape="true"/></title>
  <link rel="stylesheet" href="<c:url value="/resources/css/pages/eventForm.css"/>"/>
  <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
</head>
<body>
<main>
  <section class="booking-container">
    <h1 class="title"><spring:message code="announcement.create" htmlEscape="true"/></h1>
    <hr>
    <div class="form-wrapper">
      <c:url value="/hr/create-announcement" var="submitUrl"/>
      <form:form modelAttribute="announcementForm" method="post" enctype="multipart/form-data" action="${submitUrl}" class="form">
        <div class="form-group">
          <form:label path="title">
            <spring:message code="announcement.form.title" htmlEscape="true" javaScriptEscape="true"/>
            <spring:message code="announcement.placeholder.title" htmlEscape="true" javaScriptEscape="true" var="titlePlaceholder"/>
            <form:input path="title" placeholder="${titlePlaceholder}" cssClass="form-input"/>
          </form:label>
          <form:errors path="title" cssClass="error" element="p"/>
        </div>
        <div class="form-group">
          <form:label path="description">
            <spring:message code="announcement.form.description" htmlEscape="true" javaScriptEscape="true"/>
            <spring:message code="announcement.placeholder.description" htmlEscape="true" javaScriptEscape="true" var="descriptionPlaceholder"/>
            <form:input path="description" placeholder="${descriptionPlaceholder}" cssClass="form-input"/>
          </form:label>
          <form:errors path="description" cssClass="error" element="p"/>
        </div>

        <div class="form-group">
          <form:label path="photo" class="block mb-2 text-sm font-medium text-white">
            <spring:message code="announcement.form.image" htmlEscape="true" javaScriptEscape="true"/>
            <form:input path="photo" type="file" accept=".png, .jpg, .jpeg" class="input-field"/>
          </form:label>
          <form:errors path="photo" cssClass="error" element="p"/>

        </div>

        <div class="button-wrapper">
          <input type="submit" value="<spring:message code="announcement.create" htmlEscape="true" javaScriptEscape="true"/>" class="submit-button"/>
        </div>

      </form:form>
    </div>

  </section>
</main>
</body>
</html>
