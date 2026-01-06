<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="enterpriseDashboard.title" arguments="${enterprise.name}" htmlEscape="true" javaScriptEscape="true"/></title>
    <script src="<c:url value="https://cdn.tailwindcss.com"/> "></script>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/enteprise.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/userCard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<script src="<c:url value="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"/> "></script>
<div style="display: flex;">
    <div class="enterprise-card" >
        <h1 class="text-3xl title"> <spring:message code="enterpriseDashboard.greeting" arguments="${enterprise.name}" htmlEscape="true" javaScriptEscape="true"/></h1>
        <div class="information">
            <h3>
                <spring:message code="enterpriseDashboard.mission" arguments="${enterprise.mission}" javaScriptEscape="true" htmlEscape="true"/>
            </h3>
            <h3>
                <spring:message code="enterpriseDashboard.values" arguments="${enterprise.values}" htmlEscape="true" javaScriptEscape="true"/>
            </h3>
            <h3>
                <spring:message code="enterpriseDashboard.creation_date" arguments="${enterprise.creationDate}" javaScriptEscape="true" htmlEscape="true"/>
            </h3>
            <h3>
                <spring:message code="enterpriseDashboard.amount_employees" arguments="${employee_count}" htmlEscape="true" javaScriptEscape="true"/>
            </h3>
        </div>
        <!-- imagen -->
        <div class="images">
            <c:url value="https://img.freepik.com/free-vector/hand-drawn-business-people-illustration_52683-66661.jpg?t=st=1744036580~exp=1744040180~hmac=349bf67a2572fae169a51d1b57c929459c94eb63bcfa736f09d94ead3e391066&w=996" var="banner"/>
            <img src="${banner}" alt="<spring:message code="createEnterpriseBanner" javaScriptEscape="true" htmlEscape="true"/>"/>
        </div>
        <div>
            <a href="<c:url value="/enterprise/edit_enterprise"/>" type="button" class="btn-primary">
                <spring:message code="enterpriseDashboard.edit" htmlEscape="true" javaScriptEscape="true"/>
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="w-5 h-5 inline-block">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M16.862 4.487l1.687-1.688a1.875 1.875 0 112.652 2.652L6.832 19.82a4.5 4.5 0 01-1.897 1.13l-2.685.8.8-2.685a4.5 4.5 0 011.13-1.897L16.863 4.487zM16.862 4.487L19.5 7.125" />
                </svg>
            </a>
        </div>
    </div>
    <div class = "enterprise-right">
        <div class="enterprise-section-header">
            <h2 class="enterprise-section-title">
                <spring:message code="enterpriseDashboard.userList" htmlEscape="true" javaScriptEscape="true"/>
            </h2>
        </div>
        <div class="enterprise-info-container">
            <jsp:include page="../components/user_list.jsp" />
        </div>
        <div class="pagination-container">
            <jsp:include page="../components/pagination_item.jsp">
                <jsp:param name="total_pages" value="${userTotalSize}"/>
                <jsp:param name="item_per_page" value="${userSize}"/>
                <jsp:param name="current_page" value="${userPage}"/>
                <jsp:param name="offset" value="userPage"/>
                <jsp:param name="size" value="userSize"/>
            </jsp:include>
        </div>
    </div>
</div>
</body>
</html>
