<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/memberList.css"/>"/>
</head>
<body>
<div class="team-participants-section">
    <c:choose>
        <c:when test="${not empty teamParticipants}">
            <div class="team-participants-list-container">
                <c:forEach items="${teamParticipants}" var="participant">
                    <jsp:include page="../components/user_card.jsp">
                        <jsp:param name="username" value="${participant.user.username}"/>
                        <jsp:param name="photo" value="${participant.user.getPhoto().getId()}"/>
                        <jsp:param name="job_title" value="${participant.user.title}"/>
                        <jsp:param name="email" value="${participant.user.userEmail}"/>
                        <jsp:param name="state" value="${participant.user.userState}"/>
                    </jsp:include>
                </c:forEach>
            </div>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <div class="empty-state-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M18 18.72a9.094 9.094 0 003.741-.479 3 3 0 00-4.682-2.72m.94 3.198l.001.031c0 .225-.012.447-.037.666A11.944 11.944 0 0112 21c-2.17 0-4.207-.576-5.963-1.584A6.062 6.062 0 016 18.719m12 0a5.971 5.971 0 00-.941-3.197m0 0A5.995 5.995 0 0012 12.75a5.995 5.995 0 00-5.058 2.772m0 0a3 3 0 00-4.681 2.72 8.986 8.986 0 003.74.477m.94-3.197a5.971 5.971 0 00-.94 3.197M15 6.75a3 3 0 11-6 0 3 3 0 016 0zm6 3a2.25 2.25 0 11-4.5 0 2.25 2.25 0 014.5 0zm-13.5 0a2.25 2.25 0 11-4.5 0 2.25 2.25 0 014.5 0z" />
                    </svg>
                </div>
                <p class="empty-state-text">
                    <spring:message code="enterpriseDashboard.usersEmpty" htmlEscape="true" javaScriptEscape="true"/>
                </p>
                <a href="<c:url value="/manager/team/${teamId}/add_member"/>" class="empty-state-button">
                    <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                        <line x1="12" x2="12" y1="5" y2="19" />
                        <line x1="5" x2="19" y1="12" y2="12" />
                    </svg>
                    <spring:message code="enterpriseDashboard.usersEmpty.add" htmlEscape="true" javaScriptEscape="true"/>
                </a>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
