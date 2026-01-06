<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="enterpriseDashboard.title" arguments="${enterprise.name}" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/dashboard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/enterpriseDashboard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="dashboard">
    <div class="dashboard-header">
        <div>
            <h1 class="greeting">
                <spring:message code="enterpriseDashboard.greeting" arguments="${enterprise.name}" htmlEscape="true" javaScriptEscape="true"/>
            </h1>
        </div>
        <div class="date-time">
            <fmt:formatDate value="<%=new java.util.Date()%>" pattern="EEEE, MMMM dd, yyyy" />
        </div>
    </div>

    <div class="dashboard-grid">
        <div class="card enterprise-info-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="enterpriseDashboard.companyInfo" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
                <a href="<c:url value="/enterprise/edit_enterprise"/>" class="card-action">
                    <spring:message code="enterpriseDashboard.edit" htmlEscape="true" javaScriptEscape="true"/>
                </a>
            </div>
            <div class="enterprise-details">
                <div class="enterprise-info-item">
                        <span class="info-label">
                            <spring:message code="enterpriseDashboard.mission.label" htmlEscape="true" javaScriptEscape="true"/>:
                        </span>
                    <span class="info-value">${enterprise.mission}</span>
                </div>
                <div class="enterprise-info-item">
                        <span class="info-label">
                            <spring:message code="enterpriseDashboard.values.label" htmlEscape="true" javaScriptEscape="true"/>:
                        </span>
                    <span class="info-value">${enterprise.values}</span>
                </div>
                <div class="enterprise-info-item">
                        <span class="info-label">
                            <spring:message code="enterpriseDashboard.creation_date.label" htmlEscape="true" javaScriptEscape="true"/>:
                        </span>
                    <span class="info-value">
                         <span class="info-value">${enterprise.creationDate}</span>
                    </span>
                </div>
                <div class="enterprise-info-item">
                        <span class="info-label">
                            <spring:message code="enterpriseDashboard.amount_employees.label" htmlEscape="true" javaScriptEscape="true"/>:
                        </span>
                    <span class="info-value">${employee_count}</span>
                </div>
                <div class="enterprise-image">
                    <c:url value="https://img.freepik.com/free-vector/hand-drawn-business-people-illustration_52683-66661.jpg?t=st=1744036580~exp=1744040180~hmac=349bf67a2572fae169a51d1b57c929459c94eb63bcfa736f09d94ead3e391066&w=996" var="banner"/>
                    <img src="${banner}" alt="<spring:message code="createEnterpriseBanner" javaScriptEscape="true" htmlEscape="true"/>"/>
                </div>
            </div>
        </div>

        <div class="card employees-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="enterpriseDashboard.userList" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
                <a href="<c:url value="/user/search"/>" class="card-action">
                    <spring:message code="enterpriseDashboard.viewAll" htmlEscape="true" javaScriptEscape="true"/>
                </a>
            </div>
            <div class="employees-content">
                <jsp:include page="../components/user_list.jsp" />
                <div class="pagination-container">
                    <jsp:include page="../components/pagination_item.jsp">
                        <jsp:param name="total_pages" value="${userTotalSize}"/>
                        <jsp:param name="item_per_page" value="${userSize}"/>
                        <jsp:param name="current_page" value="${userCurrentPage}"/>
                        <jsp:param name="previousParams" value="teamsPage=${teamsCurrentPage}&teamsSize=${teamsSize}&"/>
                        <jsp:param name="offset" value="userPage"/>
                        <jsp:param name="size" value="userSize"/>
                    </jsp:include>
                </div>
            </div>
        </div>

        <div class="card teams-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="enterpriseDashboard.teams" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
                <a href="<c:url value="/manager/create_team"/>" class="card-action">
                    <spring:message code="enterpriseDashboard.teams.create" htmlEscape="true" javaScriptEscape="true"/>

                </a>
            </div>
            <div class="teams-content">
                <jsp:include page="../components/teams_list.jsp" />
            </div>
            <div class="pagination-container">
                <jsp:include page="../components/pagination_item.jsp">
                    <jsp:param name="total_pages" value="${teamsTotalSize}"/>
                    <jsp:param name="item_per_page" value="${teamsSize}"/>
                    <jsp:param name="current_page" value="${teamsCurrentPage}"/>
                    <jsp:param name="previousParams" value="userPage=${userCurrentPage}&userSize=${userSize}&"/>
                    <jsp:param name="offset" value="teamsPage"/>
                    <jsp:param name="size" value="teamsSize"/>
                </jsp:include>
            </div>
        </div>
    </div>
</div>

<script src="<c:url value='/resources/js/pages/' />"></script>
</body>
</html>
