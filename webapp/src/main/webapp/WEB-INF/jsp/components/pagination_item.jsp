<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<html>
<head>
    <meta charset="utf-8">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/components/pagination_item.css">
</head>
<body>
<div class="container">
    <c:choose>
        <c:when test="${param.current_page < 3}">
            <c:set var="begin_count" value="1"/>
            <c:choose>
                <c:when test="${param.total_pages < 3}">
                    <c:set var="end_count" value="${param.total_pages}"/>
                </c:when>
                <c:otherwise>
                    <c:set var="end_count" value="3"/>
                </c:otherwise>
            </c:choose>
        </c:when>
        <c:when test="${param.current_page > param.total_pages - 2}">
            <c:set var="begin_count" value="${param.total_pages - 2}"/>
            <c:set var="end_count" value="${param.total_pages}"/>
        </c:when>
        <c:otherwise>
            <c:set var="begin_count" value="${param.current_page - 1}"/>
            <c:set var="end_count" value="${param.current_page + 1}"/>
        </c:otherwise>
    </c:choose>

    <!-- First -->
    <c:if test="${param.total_pages>3 && param.current_page >= 3}">
        <a href="?${param.previousParams}${param.size}=${param.item_per_page}&${param.offset}=1"><spring:message code="pagination.first" htmlEscape="true" javaScriptEscape="true"/></a>
        <a href="?${param.previousParams}${param.size}=${param.item_per_page}&${param.offset}=1">1</a>
        <span><spring:message code="pagination.dots" htmlEscape="true" javaScriptEscape="true"/></span>
    </c:if>

    <!-- Middle Pages --->
    <c:if test="${param.total_pages > 1}">
        <c:forEach var="i" begin="${begin_count}" end="${end_count}">
            <a href="?${param.previousParams}${param.offset}=${i}&${param.size}=${param.item_per_page}" class="${i == param.current_page ? 'active' : ''}">
                    ${i}
            </a>
        </c:forEach>
    </c:if>

    <!-- Last -->
    <c:if test="${param.total_pages>3 && param.current_page <= param.total_pages - 2}">
        <span><spring:message code="pagination.dots" htmlEscape="true" javaScriptEscape="true"/></span>
        <a href="?${param.previousParams}${param.size}=${param.item_per_page}&${param.offset}=${param.total_pages}"><c:out value="${param.total_pages}"/></a>
        <a href="?${param.previousParams}${param.size}=${param.item_per_page}&${param.offset}=${param.total_pages}"><spring:message code="pagination.last"/></a>
    </c:if>
</div>
</body>
</html>
