<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<html>
<head>
    <title><spring:message code="manage_vacations.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/dashboard.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/denyAcceptButton.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/manage_vacations.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="dashboard">
    <div class="dashboard-header">
        <div>
            <h1 class="greeting">
                <spring:message code="manage_vacations.body.title" javaScriptEscape="true" htmlEscape="true"/>
            </h1>
        </div>
        <div class="date-time">
            <fmt:formatDate value="<%=new java.util.Date()%>" pattern="EEEE, MMMM dd, yyyy" />
        </div>
    </div>

    <div class="dashboard-grid">
        <!-- Currently on Vacation Card -->
        <div class="card vacation-users-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="manage_vacations.body.users.title" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
            </div>
            <div class="vacation-content">
                <c:choose>
                    <c:when test="${not empty usersOnVacationList}">
                        <div class="vacation-table-container">
                            <table class="vacation-table">
                                <thead>
                                <tr>
                                    <th><spring:message code="manage_vacations.body.table.header_name" javaScriptEscape="true" htmlEscape="true"/></th>
                                    <th><spring:message code="manage_vacations.body.table.header_mail" htmlEscape="true" javaScriptEscape="true"/></th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="user" items="${usersOnVacationList}">
                                    <tr>
                                        <td><c:out value="${user.username}" escapeXml="true"/></td>
                                        <td><c:out value="${user.userEmail}" escapeXml="true"/></td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                        <div class="pagination-container">
                            <jsp:include page="../components/pagination_item.jsp">
                                <jsp:param name="total_pages" value="${total_users_on_vacation_pages}"/>
                                <jsp:param name="item_per_page" value="${items_per_page}"/>
                                <jsp:param name="current_page" value="${current_page_users}"/>
                                <jsp:param name="previousParams" value="pageRequest=${current_page_requests}&sizeRequests=${items_per_page}&sizeFutures=${items_per_page}&pageFutures=${current_page_futures}&"/>
                                <jsp:param name="offset" value="pageUsers"/>
                                <jsp:param name="size" value="sizeUsers"/>
                            </jsp:include>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="vacation-empty-state">
                            <div class="empty-content">
                                <img src="<c:url value="/resources/images/dinosaur-silhouette-png.png"/>"
                                     alt="No users on vacation"
                                     class="empty-image"/>
                                <p class="empty-text">
                                    <spring:message code="manage_vacations.body.users.table.empty" javaScriptEscape="true" htmlEscape="true"/>
                                </p>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Pending Requests Card -->
        <div class="card vacation-requests-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="manage_vacations.body.pending.title" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
            </div>
            <div class="vacation-content">
                <c:choose>
                    <c:when test="${not empty vacationsList}">
                        <div class="vacation-table-container">
                            <table class="vacation-table">
                                <thead>
                                <tr>
                                    <th><spring:message code="manage_vacations.body.table.header_name" javaScriptEscape="true" htmlEscape="true"/></th>
                                    <th><spring:message code="manage_vacations.body.table.header_from" javaScriptEscape="true" htmlEscape="true"/></th>
                                    <th><spring:message code="manage_vacations.body.table.header_to" htmlEscape="true" javaScriptEscape="true"/></th>
                                    <th><spring:message code="manage_vacations.body.table.header_actions" javaScriptEscape="true" htmlEscape="true"/></th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="vacations" items="${vacationsList}">
                                    <tr>
                                        <td><c:out value="${vacations.username}" escapeXml="true"/></td>
                                        <td><c:out value="${vacations.getFromDateFormatted()}" escapeXml="true"/></td>
                                        <td><c:out value="${vacations.getToDateFormatted()}" escapeXml="true"/></td>
                                        <td>
                                            <div class="vacation-actions">
                                                <c:url value="/hr/manage_vacations/accept_request" var="acceptUrl"/>
                                                <form method="post" action="${acceptUrl}" class="action-form">
                                                    <input type="hidden" name="vacationId" value="${vacations.vacationId}"/>
                                                    <button type="submit" class="submit-button-accept">
                                                        <svg xmlns="http://www.w3.org/2000/svg" fill="none"
                                                             viewBox="0 0 24 24" stroke-width="1.5"
                                                             stroke="currentColor" class="action-icon">
                                                            <path stroke-linecap="round" stroke-linejoin="round"
                                                                  d="m4.5 12.75 6 6 9-13.5"></path>
                                                        </svg>
                                                    </button>
                                                </form>
                                                <c:url value="/hr/manage_vacations/deny_request" var="denyUrl"/>
                                                <form method="post" action="${denyUrl}" class="action-form">
                                                    <input type="hidden" name="vacationId" value="${vacations.vacationId}"/>
                                                    <button type="submit" class="submit-button-deny">
                                                        <svg xmlns="http://www.w3.org/2000/svg" fill="none"
                                                             viewBox="0 0 24 24" stroke-width="1.5"
                                                             stroke="currentColor" class="action-icon">
                                                            <path stroke-linecap="round" stroke-linejoin="round"
                                                                  d="M6 18 18 6M6 6l12 12"></path>
                                                        </svg>
                                                    </button>
                                                </form>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                        <div class="pagination-container">
                            <jsp:include page="../components/pagination_item.jsp">
                                <jsp:param name="total_pages" value="${total_vacations_pages}"/>
                                <jsp:param name="item_per_page" value="${items_per_page}"/>
                                <jsp:param name="current_page" value="${current_page_requests}"/>
                                <jsp:param name="previousParams" value="pageUsers=${current_page_users}&sizeUsers=${items_per_page}&sizeFutures=${items_per_page}&pageFutures=${current_page_futures}&"/>
                                <jsp:param name="offset" value="pageRequest"/>
                                <jsp:param name="size" value="sizeRequest"/>
                            </jsp:include>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="vacation-empty-state">
                            <div class="empty-content">
                                <img src="<c:url value="/resources/images/tracks.png" />"
                                     alt="No pending requests"
                                     class="empty-image"/>
                                <p class="empty-text">
                                    <spring:message code="manage_vacations.body.pending.table.empty"/>
                                </p>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Future Vacations Card -->
        <div class="card vacation-future-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="manage_vacations.futurevacations.title" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
            </div>
            <div class="vacation-content">
                <c:choose>
                    <c:when test="${not empty futureVacationsList}">
                        <div class="vacation-table-container">
                            <table class="vacation-table">
                                <thead>
                                <tr>
                                    <th><spring:message code="manage_vacations.body.table.header_name" javaScriptEscape="true" htmlEscape="true"/></th>
                                    <th><spring:message code="manage_vacations.body.table.header_from" javaScriptEscape="true" htmlEscape="true"/></th>
                                    <th><spring:message code="manage_vacations.body.table.header_to" htmlEscape="true" javaScriptEscape="true"/></th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="vacations" items="${futureVacationsList}">
                                    <tr>
                                        <td><c:out value="${vacations.username}" escapeXml="true"/></td>
                                        <td><c:out value="${vacations.getFromDateFormatted()}" escapeXml="true"/></td>
                                        <td><c:out value="${vacations.getToDateFormatted()}" escapeXml="true"/></td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                        <div class="pagination-container">
                            <jsp:include page="../components/pagination_item.jsp">
                                <jsp:param name="total_pages" value="${total_future_vacations_pages}"/>
                                <jsp:param name="item_per_page" value="${items_per_page}"/>
                                <jsp:param name="current_page" value="${current_page_futures}"/>
                                <jsp:param name="previousParams" value="pageUsers=${current_page_users}&sizeUsers=${items_per_page}&pageRequest=${current_page_requests}&sizeRequests=${items_per_page}&"/>
                                <jsp:param name="offset" value="pageFutures"/>
                                <jsp:param name="size" value="sizeFutures"/>
                            </jsp:include>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="vacation-empty-state">
                            <div class="empty-content">
                                <p class="empty-text">
                                    <spring:message code="manage_vacations.nofuture"/>
                                </p>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</div>
</body>
</html>