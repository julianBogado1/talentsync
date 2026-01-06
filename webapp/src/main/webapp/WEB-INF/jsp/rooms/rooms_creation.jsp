<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <title><spring:message code="room.creation.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/form.css"/>" />
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/createRooms.css"/>" />
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/button.css"/>" />
</head>
<body>
<main>
    <section class="booking-container">
        <h1 class="title"><spring:message code="room.creation.form.title" htmlEscape="true" javaScriptEscape="true"/></h1>
        <hr>
        <div class="form-wrapper">
            <c:url value="/hr/rooms/createroom" var="submitUrl"/>
            <form:form modelAttribute="roomForm" method="post" action="${submitUrl}" class="form">


                <input type="hidden" name="id" value="${param.id}"/>
                <form:hidden path="enterprise"/>


                <div class="global-error">
                    <form:errors path="" cssClass="error" element="p" />
                </div>

                <spring:message code="room.form.placeholder.building" var="springMessage_buildingPlaceholder" javaScriptEscape="true" htmlEscape="true"/>
                <div class="form-group">
                    <spring:message code="room.form.building" htmlEscape="true" javaScriptEscape="true"/>
                    <form:label path="building">
                        <form:input path="building"
                                    placeholder="${fn:escapeXml(springMessage_buildingPlaceholder)}"
                                    cssClass="form-input"
                                    cssErrorClass="form-input form-input-error"/>
                    </form:label>
                    <form:errors path="building" cssClass="error" element="p"/>
                    <spring:message code="room.form.options" htmlEscape="true" javaScriptEscape="true" />
                    <c:forEach items="${buildingList}" var="building">
                        | <c:out value="${building}"/> |
                    </c:forEach>

                </div>

                <spring:message code="room.form.placeholder.name" var="springMessage_namePlaceholder" htmlEscape="true" javaScriptEscape="true"/>
                <div class="form-group">
                    <form:label path="name">
                        <spring:message code="room.form.name" htmlEscape="true" javaScriptEscape="true"/>
                        <form:input path="name"
                                    placeholder="${fn:escapeXml(springMessage_namePlaceholder)}"
                                    cssClass="form-input"
                                    cssErrorClass="form-input form-input-error"/>
                    </form:label>
                    <form:errors path="name" cssClass="error" element="p"/>
                </div>

                <div class="form-group">
                    <form:label path="floor">
                        <spring:message code="room.form.floor" htmlEscape="true" javaScriptEscape="true"/>
                        <form:input path="floor" type="number" min="0" cssClass="form-input" cssErrorClass="form-input form-input-error"/>
                    </form:label>
                    <form:errors path="floor" cssClass="error" element="p"/>
                </div>

                <div class="form-group">
                    <form:label path="capacity">
                        <spring:message code="room.form.capacity" htmlEscape="true" javaScriptEscape="true"/>
                        <form:input path="capacity" type="number" min="1" cssClass="form-input" cssErrorClass="form-input form-input-error"/>
                    </form:label>
                    <form:errors path="capacity" cssClass="error" element="p"/>
                </div>
                <div class="form-group">
                    <jsp:include page="../components/amenityMultiSelector.jsp">
                        <jsp:param name="user_id" value="${user_id}"/>
                        <jsp:param name="enterprise_id" value="${param.id}"/>
                    </jsp:include>
                </div>
                <div class="button-wrapper">
                    <input type="submit" value="<spring:message code='room.form.submitButton' htmlEscape="true" javaScriptEscape="true"/>" class="button"/>
                </div>
            </form:form>
            <c:if test="${limit == true}">
                <div class="amenity-button-outside">
                    <jsp:include page="../components/addAmenityButton.jsp">
                        <jsp:param name="user_id" value="${user_id}"/>
                        <jsp:param name="enterprise_id" value="${param.id}"/>
                    </jsp:include>
                </div>
            </c:if>
        </div>
    </section>
</main>
</body>
</html>