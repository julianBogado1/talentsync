<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title><spring:message code="setUser.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/pages/set_user.css">
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<main>
    <section class="form-card">
        <h1 class="title"><spring:message code="setUser.form.title" htmlEscape="true" javaScriptEscape="true"/></h1>

        <c:url value="/set_user?token=${token}" var="submitUrl"/>
        <form:form modelAttribute="setUserDetailsForm" method="POST" action="${submitUrl}">
            <form:label path="userId">
                <form:input path="userId" type="hidden" value="${user_id}"/>
            </form:label>


            <div style="display: flex; flex-direction: column; padding: 0 2rem;">
                <div class="global-error">
                    <form:errors path="" cssClass="error" element="p"/>
                </div>

                <div class="row-container">
                    <div class="column-container">
                        <div class="form-group">
                            <form:label path="password" cssClass="form-label">
                                <div class="form-label-text">
                                    <spring:message code="setUser.form.password" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                                <form:input path="password" type="password" cssClass="form-input"
                                            cssErrorClass="form-input form-input-error"/>
                            </form:label>
                            <form:errors path="password" cssClass="error" element="p"/>
                        </div>

                        <div class="form-group">
                            <form:label path="repeatPassword" cssClass="form-label">
                                <div class="form-label-text">
                                    <spring:message code="setUser.form.repeatPassword" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                                <form:input path="repeatPassword" type="password" cssClass="form-input"
                                            cssErrorClass="form-input form-input-error"/>
                            </form:label>
                            <form:errors path="repeatPassword" cssClass="error" element="p"/>
                        </div>
                    </div>

                    <div class="column-container">
                        <div class="form-group">
                            <form:label path="jobTitle">
                                <div class="form-label-text">
                                    <spring:message code="setUser.form.jobTitle" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                                <spring:message code="setUser.form.jobTitle.placehoder" htmlEscape="true" javaScriptEscape="true" var="jobPlaceholder" />

                                <form:input path="jobTitle" placeholder="${jobPlaceholder}" cssClass="form-input"
                                            cssErrorClass="form-input form-input-error"/>
                            </form:label>
                            <form:errors path="jobTitle" cssClass="error" element="p"/>
                        </div>

                        <div class="form-group">
                            <form:label path="bio" cssClass="form-label" >
                                <div class="form-label-text">
                                    <spring:message code="setUser.form.biography" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                                <form:textarea path="bio" rows="5" cols="50" cssClass="form-input"
                                               cssErrorClass="form-input form-input-error"/>
                            </form:label>
                            <form:errors path="bio" cssClass="error" element="p"/>
                        </div>
                    </div>
                </div>
            </div>

            <div class="footer">
                <p><spring:message code="setUser.form.footer" htmlEscape="true" javaScriptEscape="true"/></p>
            </div>

            <div class="button-wrapper">
                <input type="submit"
                       value="<spring:message code="setUser.form.button" htmlEscape="true" javaScriptEscape=""/>"
                       class="button"/>
            </div>
        </form:form>
    </section>
</main>
</body>
</html>
