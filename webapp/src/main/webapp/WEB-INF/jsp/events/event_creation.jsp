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
        <h1 class="title"><spring:message code="event.create" htmlEscape="true"/></h1>
        <hr>
        <div class="form-wrapper">
            <c:url value="/hr/create-event" var="submitUrl"/>
            <form:form modelAttribute="eventForm" method="post" action="${submitUrl}" class="form">
                 <div class="form-group">
                    <form:label path="title">
                        <spring:message code="event.title" htmlEscape="true" javaScriptEscape="true"/>
                        <spring:message code="event.placeholder.title" htmlEscape="true" javaScriptEscape="true" var="titlePlaceholder"/>
                        <form:input path="title" placeholder="${titlePlaceholder}" cssClass="form-input"/>
                    </form:label>
                    <form:errors path="title" cssClass="error" element="p"/>
                </div>
                <div class="form-group">
                    <form:label path="description">
                        <spring:message code="event.description" htmlEscape="true" javaScriptEscape="true"/>
                        <spring:message code="event.placeholder.description" htmlEscape="true" javaScriptEscape="true" var="descriptionPlaceholder"/>
                        <form:input path="description" placeholder="${descriptionPlaceholder}" cssClass="form-input"/>
                    </form:label>
                    <form:errors path="description" cssClass="error" element="p"/>
                </div>
                <div class="form-group">
                    <form:label path="timeFrom">
                        <spring:message code="event.from" htmlEscape="true" javaScriptEscape="true"/>
                        <spring:message code="event.placeholder.title" htmlEscape="true" javaScriptEscape="true" var="dateFormatPlaceholder"/>
                        <form:input path="timeFrom" type="datetime-local" placeholder="${dateFormatPlaceholder}" cssClass="form-input" style="color: var(--color-text-primary); background-color: var(--color-bg-primary); color-scheme: dark;"/>
                    </form:label>
                    <form:errors path="timeFrom" cssClass="error" element="p"/>
                </div>

                <div class="form-group">
                    <form:label path="bookedMinutes">
                        <spring:message code="event.form.timeFrame" javaScriptEscape="true" htmlEscape="true"/>
                        <form:select path="bookedMinutes" class="form-input">
                            <form:option value="15"><spring:message code="event.form.15min" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="30"><spring:message code="event.form.30min" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="45"><spring:message code="event.form.45min" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="60"><spring:message code="event.form.1hour" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="180"><spring:message code="event.form.3hours" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="480"><spring:message code="event.form.8hours" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="720"><spring:message code="event.form.12hours" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="1440"><spring:message code="event.form.1day" javaScriptEscape="true" htmlEscape="true"/></form:option>
                        </form:select>
                    </form:label>
                    <form:errors path="bookedMinutes" cssClass="error" element="p"/>
                </div>

                <div class="form-group">
                    <jsp:include page="../components/dropDown.jsp" />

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
