<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/searchUserList.css"/>"/>
</head>
<body>
<div class="user-profile-section">
    <c:choose>
        <c:when test="${not empty users}">
            <div class="user-profile-list-container">
                <c:forEach items="${users}" var="user">
                    <jsp:include page="../components/searchUserCard.jsp">
                        <jsp:param name="user_id" value="${user.userId}"/>
                        <jsp:param name="username" value="${user.username}"/>
                        <jsp:param name="photo" value="${user.getPhoto().getId()}"/>
                        <jsp:param name="job_title" value="${user.title}"/>
                        <jsp:param name="bio" value="${user.bio}"/>
                        <jsp:param name="user_email" value="${user.userEmail}"/>
                        <jsp:param name="user_state" value="${user.userState}"/>
                    </jsp:include>
                </c:forEach>
            </div>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <div class="empty-state-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                        <path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2" />
                        <circle cx="9" cy="7" r="4" />
                        <path d="M23 21v-2a4 4 0 0 0-3-3.87" />
                        <path d="M16 3.13a4 4 0 0 1 0 7.75" />
                    </svg>
                </div>
                <p class="empty-state-text">
                    <spring:message code="userProfileList.usersEmpty" htmlEscape="true" javaScriptEscape="true"/>
                </p>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
