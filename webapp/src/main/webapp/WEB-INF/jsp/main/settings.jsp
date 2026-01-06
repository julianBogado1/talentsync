<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>


<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="settings.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/createUser.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/formTextInputField.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/button.css"/>"/>

    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<main>
    <div class="register-container">
        <div class="register-left">
            <div class="form-container">
                <div class="form-wrapper">
                    <c:url value="/settings" var="postPath"/>
                    <form:form modelAttribute="settingsForm" action="${postPath}" method="post" enctype="multipart/form-data" style="display: flex; flex-direction: column; flex: 1;">

                        <div class="form-group">
                            <form:label path="image" class="form-label-text">
                                <spring:message code="settings.set.image" htmlEscape="true"/>
                            </form:label>
                            <form:input path="image" type="file" accept=".png, .jpg, .jpeg" class="form-input"/>
                        </div>

                        <div class="form-group">
                            <form:label path="title" class="form-label-text">
                                <spring:message code="settings.set.title" htmlEscape="true"/>
                            </form:label>
                            <form:errors path="title" cssClass="error" element="p"/>
                            <form:input path="title" class="form-input"/>
                        </div>
                        <div class="form-group">
                            <form:label path="bio" class="form-label-text">
                                <spring:message code="settings.set.bio" htmlEscape="true"/>
                            </form:label>
                            <form:errors path="bio" cssClass="error" element="p"/>
                            <form:input path="bio" class="form-input" type="textarea"/>
                        </div>

                        <div class="form-group">
                            <form:label path="language" class="form-label-text">
                                <form:errors path="language" cssClass="error" element="p"/>
                                <spring:message  code="settings.set.language" htmlEscape="true"/>
                            </form:label>
                            <form:select
                                    path="language"
                                    cssClass="form-input"
                                    cssErrorClass="form-input form-input-error"
                            >
                                <c:forEach var="lang" items="${languages}">
                                    <form:option value="${lang.tag}">
                                        <spring:message code="settings.set.language.${lang.tag}" htmlEscape="true"/>
                                    </form:option>
                                </c:forEach>
                            </form:select>
                        </div>

                        <div class="button-wrapper">
                            <input type="submit" value="<spring:message code='settings.save' htmlEscape="true"/>"
                                   class="button"/>
                        </div>

                    </form:form>
                </div>
            </div>
        </div>
        <div class="settings-right">
            <div class="create-banner">
                <img src="<c:url value='/resources/images/team.png' />" alt="Team" />
            </div>
        </div>
    </div>


</main>
</body>
</html>