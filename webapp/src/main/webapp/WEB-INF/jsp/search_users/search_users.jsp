<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="search.title" htmlEscape="true"/> </title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/reservations.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/search.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/searchUsers.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/table.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<section class ="search-page">
    <div class ="search-header">
        <div class="search-header-content">
            <div class="header-text">
                <h1 class="search-title">
                    <spring:message code="search.title" htmlEscape="true" javaScriptEscape="true"/>
                </h1>
                <p class="search-subtitle">
                    <spring:message code="search.subtitle" htmlEscape="true" javaScriptEscape="true"/>
                </p>
            </div>
        </div>
    </div>
    <div class="search-controls">
        <div class="search-controls-content">
            <c:url value="/user/search/" var="searchUrl"/>
            <form method="get" action="${searchUrl}" class="search-form">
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
                                <option value="${area.name()}" <c:if test="${param.area.getCode() == area.getCode()}">selected</c:if>>
                                        ${area.getLocalizedName(lang)}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="team" class="form-label">
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                <path stroke-linecap="round" stroke-linejoin="round" d="M18 18.72a9.094 9.094 0 003.741-.479 3 3 0 00-4.682-2.72m.94 3.198l.001.031c0 .225-.012.447-.037.666A11.944 11.944 0 0112 21c-2.17 0-4.207-.576-5.963-1.584A6.062 6.062 0 016 18.719m12 0a5.971 5.971 0 00-.941-3.197m0 0A5.995 5.995 0 0012 12.75a5.995 5.995 0 00-5.058 2.772m0 0a3 3 0 00-4.681 2.72 8.986 8.986 0 003.74.477m.94-3.197a5.971 5.971 0 00-.94 3.197M15 6.75a3 3 0 11-6 0 3 3 0 016 0zm6 3a2.25 2.25 0 11-4.5 0 2.25 2.25 0 014.5 0zm-13.5 0a2.25 2.25 0 11-4.5 0 2.25 2.25 0 014.5 0z" />
                            </svg>
                            <spring:message code="search.team" htmlEscape="true" javaScriptEscape="true"/>
                        </label>
                        <select name="team" id="team" class="form-select" required>
                            <c:forEach items="${teamList}" var="team">
                                <option value="${team.teamId}" <c:if test="${param.team == team.teamId}">selected</c:if>>
                                    <c:out value="${team.teamName}" escapeXml="true"/>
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
    <div class="search-results">
        <div class="search-results-content">
            <div class="results-container">
                <jsp:include page="../components/searchUserList.jsp"/>
            </div>

            <div class="pagination-wrapper">
                <jsp:include page="../components/pagination_item.jsp">
                    <jsp:param name="total_pages" value="${usersTotalSize}" />
                    <jsp:param name="item_per_page" value="${size}" />
                    <jsp:param name="current_page" value="${currentPage}" />
                    <jsp:param name="offset" value="usersPage"/>
                    <jsp:param name="size" value="usersSize" />
                    <jsp:param name="previousParams" value="tag=${userArea}&asc=${ascendent}&team=${param.team}&"/>
                </jsp:include>
            </div>
        </div>
    </div>
</section>
</body>
</html>
