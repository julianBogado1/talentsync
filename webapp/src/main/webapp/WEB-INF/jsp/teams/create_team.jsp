<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="event.create" htmlEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/eventForm.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<main>
    <section class="booking-container">
        <h1 class="title"><spring:message code="team.create.form.name" htmlEscape="true"/></h1>
        <hr>
        <div class="form-wrapper">
            <c:url value="/manager/create_team" var="submitUrl"/>
            <form:form modelAttribute="createTeamForm" method="post" action="${submitUrl}" class="form">
                <div class="form-group">
                    <form:label path="name">
                        <spring:message code="team.create.name" htmlEscape="true" javaScriptEscape="true"/>
                        <spring:message code="team.create.name.placeholder" htmlEscape="true" javaScriptEscape="true" var="titlePlaceholder"/>
                        <form:input path="name" placeholder="${titlePlaceholder}" cssClass="form-input"/>
                    </form:label>
                    <form:errors path="name" cssClass="error" element="p"/>
                </div>
                <div class="form-group">
                    <form:label path="description">
                        <spring:message code="team.create.desc" htmlEscape="true" javaScriptEscape="true"/>
                        <spring:message code="team.create.desc.placeholder" htmlEscape="true" javaScriptEscape="true" var="descriptionPlaceholder"/>
                        <form:input path="description" placeholder="${descriptionPlaceholder}" cssClass="form-input"/>
                    </form:label>
                    <form:errors path="description" cssClass="error" element="p"/>
                </div>
                <div class="button-wrapper">
                    <input type="submit" value="<spring:message code="event.create.button" htmlEscape="true" javaScriptEscape="true"/>" class="submit-button"/>
                </div>

            </form:form>
        </div>

    </section>
</main>
</body>
</html>
