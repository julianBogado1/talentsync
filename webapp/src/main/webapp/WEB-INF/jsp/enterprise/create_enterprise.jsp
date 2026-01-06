<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="enterprise.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <script src="<c:url value="https://cdn.tailwindcss.com"/> "></script>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/login.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/formTextInputField.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/enterpriseCreation.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
    <link rel="stylesheet" href="<c:url value="/resources/css/animations/transitions.css"/>"/>
</head>
<body>
    <div class="enterprisecreate-container">
        <div class="enterprisecreate-left">
            <div class="enterprisecreate-content">
                <div class="logo-container">
                    <img src="${pageContext.request.contextPath}/resources/images/logo.png" alt="Logo" class="logo">
                </div>

                <h1 class="login-title"><spring:message code="createEnterprise" htmlEscape="true" javaScriptEscape="true"/></h1>
                <p class="login-subtitle"><spring:message code="createEnterprise.subtitle" htmlEscape="true" javaScriptEscape="true"/></p>

                <div class="enterprisecreate-form-container">
                    <c:url value="/create_enterprise" var="postPath"/>
                    <form:form modelAttribute="createEnterpriseForm" action="${postPath}" method="post" enctype="multipart/form-data">
                        <div class="form-group">
                            <form:errors path="name" cssClass="error" element="p"/>
                            <form:label path="name" class="block mb-2 text-sm font-medium text-white">
                                <spring:message code="enterpriseForm.name" htmlEscape="true" javaScriptEscape="true"/>
                                <form:input path="name" htmlEscape="true" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full px-4 py-3"/>
                            </form:label>
                        </div>
                        <div class="form-group">
                            <form:errors path="mission" cssClass="error" element="p"/>
                            <form:label path="mission" class="block mb-2 text-sm font-medium text-white">
                                <spring:message code="enterpriseForm.mission" htmlEscape="true" javaScriptEscape="true"/>
                                <form:input path="mission" htmlEscape="true" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full px-4 py-3"/>
                            </form:label>
                        </div>
                        <div class="form-group">
                            <form:errors path="values" cssClass="error" element="p"/>
                            <form:label path="values" class="block mb-2 text-sm font-medium text-white">
                                <spring:message code="enterpriseForm.values" htmlEscape="true" javaScriptEscape="true"/>
                                <form:input path="values" htmlEscape="true" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full px-4 py-3"/>
                            </form:label>
                        </div>
                        <div class="form-group">
                            <form:label path="imageMultipartFile" class="block mb-2 text-sm font-medium text-white">
                                <%--                        <form:errors path="imageNotEmpty" cssClass="error" element="p"/>--%>
                                <spring:message code="enterpriseForm.image" htmlEscape="true" javaScriptEscape="true"/>
                                <form:input path="imageMultipartFile" type="file" accept=".png, .jpg, .jpeg" class="input-field"/>
                            </form:label>
                        </div>
                        <div class="form-group">
                            <form:errors path="email" cssClass="error" element="p"/>
                            <form:label path="email" class="block mb-2 text-sm font-medium text-white">
                                <spring:message code="enterpriseForm.email" htmlEscape="true" javaScriptEscape="true"/>
                                <form:input path="email" htmlEscape="true" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full px-4 py-3"/>
                            </form:label>
                        </div>
                        <div>
                            <input type="submit" value="<spring:message code="enterpriseForm.create" htmlEscape="true" javaScriptEscape="true"/>" class="button"/>
                        </div>
                    </form:form>
                </div>
            </div>
        </div>
        <div class="enterprisecreate-right">
            <img src="${pageContext.request.contextPath}/resources/images/team_login.png" alt="Team" class="team-image">
        </div>
    </div>
</body>
</html>
