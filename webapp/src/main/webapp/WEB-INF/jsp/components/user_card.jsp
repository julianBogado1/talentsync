<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <title><spring:message code="roomcard.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/userCard.css"/>"/>
</head>
<body>
<div class="user-card">
    <div class="user-card-content">
        <div class="user-card-header">
            <div class="user-card-title">
                <h3 class="user-name"><c:out value="${param.username}" escapeXml="true"/></h3>
                <p class="user-job-title"><c:out value="${param.job_title}" escapeXml="true"/></p>
            </div>
            <div class="user-img-wrapper">
                <img src="${pageContext.request.contextPath}/images/${param.photo}" class="user-img" alt="User avatar"/>
                <span class="user-status-indicator ${param.state == 0 ? 'active' : 'inactive'}"></span>
            </div>
        </div>

        <div class="user-card-info">
            <div class="info-item">
                <svg xmlns="http://www.w3.org/2000/svg" class="user-info-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <rect width="20" height="16" x="2" y="4" rx="2" />
                    <path d="m22 7-8.97 5.7a1.94 1.94 0 0 1-2.06 0L2 7" />
                </svg>
                <p class="info-text"><c:out value="${param.email}" escapeXml="true"/></p>
            </div>

            <div class="info-item">
                <svg xmlns="http://www.w3.org/2000/svg" class="user-info-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="12" cy="12" r="10" />
                    <path d="M12 8v4l2 2" />
                </svg>
                <p class="info-text">
                    <c:choose>
                        <c:when test="${param.state == 0}">
                            <spring:message code="userCard.info_active" arguments="${param.job_title}" htmlEscape="true" javaScriptEscape="true"/>
                        </c:when>
                        <c:otherwise>
                            <spring:message code="userCard.info_off" arguments="${param.job_title}" htmlEscape="true" javaScriptEscape="true"/>
                        </c:otherwise>
                    </c:choose>
                </p>
            </div>
        </div>
    </div>
</div>
</body>
</html>