<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <title><spring:message code="roomcard.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/searchUserCard.css"/>"/>
</head>
<body>
<div class="user-profile-card">
    <div class="user-profile-card-content">
        <div class="user-avatar-section">
            <img src="<c:url value='/images/${param.photo}'/>" class="user-profile-avatar">
            <div class="user-status-indicator ${param.user_state == 0 ? 'active' : 'inactive'}"></div>
        </div>

        <div class="user-info-section">
            <h3 class="user-profile-name"><c:out value="${param.username}" escapeXml="true"/></h3>
            <p class="user-profile-role"><c:out value="${param.job_title}" escapeXml="true"/></p>
            <c:choose>
                <c:when test="${not empty param.bio}">
                    <p class="user-profile-bio"><c:out value="${param.bio}" escapeXml="true"/></p>
                </c:when>
                <c:otherwise>
                    <p class="user-profile-bio user-bio-empty">
                        <spring:message code="userProfileCard.noBio" htmlEscape="true" javaScriptEscape="true"/>
                    </p>
                </c:otherwise>
            </c:choose>
        </div>

        <div class="email-action-section">
            <c:url var="deleteTeamParticipantUrl" value="/manager/team/${teamId}/delete_member"/>
            <form:form action="${deleteTeamParticipantUrl}" method="post" modelAttribute="deleteTeamParticipantForm" style="display:inline;">
                <form:hidden path="userId" value="${param.user_id}" />
                <form:hidden path="teamId" value="${teamId}" />
                <button type="submit" class="icon-button" title="<spring:message code="reservation.delete" />">
                    <!-- Ícono de tacho de basura -->
                    <svg xmlns="http://www.w3.org/2000/svg"
                         fill="none" viewBox="0 0 24 24"
                         stroke-width="1.5" stroke="currentColor"
                         class="trash-icon">
                        <path stroke-linecap="round" stroke-linejoin="round"
                              d="M6 18L6 9M10 18L10 9M14 18L14 9M18 6L6 6M19.5 6L4.5 6M9 6V4.5A1.5 1.5 0 0110.5 3h3A1.5 1.5 0 0115 4.5V6" />
                    </svg>
                </button>
            </form:form>
        </div>
    </div>
</div>
</body>
</html>