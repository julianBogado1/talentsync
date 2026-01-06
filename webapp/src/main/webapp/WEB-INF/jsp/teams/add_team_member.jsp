<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="reservation.title" htmlEscape="true" javaScriptEscape="true"/> </title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/reservations.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/table.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/search.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/searchUsers.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/searchForm.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<section>
    <div class="form-wrapper">
        <h1 class="page-title"><spring:message code="teamDashboard.addMember" htmlEscape="true" javaScriptEscape="true"/></h1>
        <div class="search-controls">
            <div class="search-controls-content">
                <c:url value="/manager/team/${teamId}/add_member" var="addUrl"/>
                <form method="get" action="${addUrl}" class="search-form">
                    <div class="search-form-grid">
                        <!-- Area Filter -->
                        <div class="form-group">
                            <label for="tag" class="form-label">
                                <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                    <path d="M3 7V5c0-1.1.9-2 2-2h2l2 2h10a2 2 0 0 1 2 2v2"/>
                                    <path d="M3 7v10c0 1.1.9 2 2 2h14a2 2 0 0 0 2-2V7"/>
                                    <path d="M8 12h8"/>
                                </svg>
                                <spring:message code="search.area" htmlEscape="true" javaScriptEscape="true"/>
                            </label>
                            <select name="tag" id="tag" class="form-select" required>
                                <c:forEach var="area" items="${tagsList}">
                                    <option value="${area.name()}"
                                            <c:choose>
                                                <c:when test="${empty param.tag}">
                                                    <c:if test="${area.getCode() == 8}">selected</c:if>
                                                </c:when>
                                                <c:otherwise>
                                                    <c:if test="${param.tag == area.name()}">selected</c:if>
                                                </c:otherwise>
                                            </c:choose>
                                    >
                                            ${area.getLocalizedName(lang)}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-group">
                            <label class="form-label">
                                <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                    <path d="M3 6h18"/>
                                    <path d="M7 12h10"/>
                                    <path d="M10 18h4"/>
                                </svg>
                                <spring:message code="search.sortOrder" htmlEscape="true" javaScriptEscape="true"/>
                            </label>
                            <div class="radio-group">
                                <label class="radio-option">
                                    <input type="radio" name="asc" value="true" <c:if test="${param.asc == null || param.asc == 'true'}">checked</c:if> required>
                                    <span class="radio-custom"></span>
                                    <span class="radio-text">
                                        <spring:message code="search.asc" htmlEscape="true" javaScriptEscape="true"/>
                                    </span>
                                </label>
                                <label class="radio-option">
                                    <input type="radio" name="asc" value="false" <c:if test="${param.asc == 'false'}">checked</c:if> required>
                                    <span class="radio-custom"></span>
                                    <span class="radio-text">
                                        <spring:message code="search.desc" htmlEscape="true" javaScriptEscape="true"/>
                                    </span>
                                </label>
                            </div>
                        </div>


                        <div class="form-group search-button-group">
                            <button type="submit" class="button">
                                <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                    <circle cx="11" cy="11" r="8"/>
                                    <path d="m21 21-4.35-4.35"/>
                                </svg>
                                <span><spring:message code="search.button" htmlEscape="true" javaScriptEscape="true"/></span>
                            </button>
                        </div>
                    </div>
                </form>
            </div>
        </div>
        <div class="results-container">
            <jsp:include page="../components/addUserList.jsp"/>
        </div>
    </div>
    <div class="pagination-container">
        <jsp:include page="../components/pagination_item.jsp">
            <jsp:param name="total_pages" value="${userTotalSize}"/>
            <jsp:param name="item_per_page" value="${teamMembersSize}"/>
            <jsp:param name="current_page" value="${teamMembersCurrentPage}"/>
            <jsp:param name="offset" value="userPage"/>
            <jsp:param name="size" value="userSize"/>
        </jsp:include>
    </div>
</section>
</body>
</html>
