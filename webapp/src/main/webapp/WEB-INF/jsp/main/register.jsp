<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>


<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="register.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/createUser.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="register-container">
    <div class="register-left">
        <h1 class="register-title"><spring:message code="register.title" htmlEscape="true" javaScriptEscape="true"/></h1>
        <div class="register-content">
                    <c:url value="${url}" var="postPath"/>
                    <form:form modelAttribute="createUserForm" action="${postPath}" method="post">
                        <form:hidden path="enterpriseId" value="${enterpriseId}"/>
                        <div class="form-group">
                            <form:label path="username">
                                <div class="form-label-text">
                                    <spring:message code="register.username" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                                <form:input path="username" cssClass="form-input"
                                            cssErrorClass="form-input form-input-error"/>
                            </form:label>
                            <form:errors path="username" cssClass="error" element="p"/>
                        </div>

                        <div class="form-group">
                            <form:label path="email" >
                                <div class="form-label-text">
                                    <spring:message code="register.email" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                                <form:input path="email" cssClass="form-input"
                                            cssErrorClass="form-input form-input-error"/>
                            </form:label>
                            <form:errors path="email" cssClass="error" element="p"/>
                        </div>

                        <div class="form-group">
                            <form:label path="birthday">
                                <div class="form-label-text">
                                    <spring:message code="register.birthday" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                                <spring:message code="event.placeholder.dateFormat" htmlEscape="true" javaScriptEscape="true" var="datePlaceholder"/>

                                <form:input path="birthday" type="date" placeholder="${datePlaceholder}" cssClass="form-input"
                                            cssErrorClass="form-input form-input-error" style="color: var(--color-text-primary); background-color: var(--color-bg-primary); color-scheme: dark;"/>
                            </form:label>
                            <form:errors path="birthday" cssClass="error" element="p"/>

                        </div>

                        <div class="form-group">
                            <form:label path="role">
                                <div class="form-label-text">
                                    <spring:message code="register.userarea" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                            </form:label>
                            <form:select path="userArea" cssClass="form-input" cssErrorClass="form-input form-input-error">
                                <c:forEach var="area" items="${userArea}">
                                    <c:if test="${area.code != 8}">
                                        <form:option value="${area.name()}">
                                            ${area.getLocalizedName(lang)}
                                        </form:option>
                                    </c:if>
                                </c:forEach>
                            </form:select>
                        </div>

                        <div class="form-group">
                            <form:label path="role">
                                <div class="form-label-text">
                                    <spring:message code="register.role" htmlEscape="true" javaScriptEscape="true"/>
                                </div>
                            </form:label>
                            <form:select path="role" cssClass="form-input" cssErrorClass="form-input form-input-error">
                                <c:forEach var="role" items="${roles}">
                                    <form:option value="${role.name()}">
                                        ${role.getLocalizedName(lang)}
                                    </form:option>
                                </c:forEach>
                            </form:select>
                        </div>

                        <div class="form-group">
                            <input type="submit"
                                   value="<spring:message code="register.submit" htmlEscape="true" javaScriptEscape="true"/>"
                                   class="button"/>
                        </div>
                    </form:form>
            </div>
        </div>
    <div class="register-right">
        <img src="${pageContext.request.contextPath}/resources/images/team_register.png" alt="Team" class="team-image">
    </div>
    </div>
</body>
</html>