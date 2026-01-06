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
            <c:choose>
                <c:when test="${not empty param.photo}">
                    <img src="<c:url value='/photo/${param.photo}'/>" class="user-profile-avatar">
                </c:when>
                <c:otherwise>
                    <div class="user-profile-avatar user-profile-avatar-placeholder">
                        <span class="avatar-initial">${param.username.substring(0,1).toUpperCase()}</span>
                    </div>
                </c:otherwise>
            </c:choose>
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
            <c:url var="addTeamMemberUrl" value="/manager/team/add_member"/>
            <form:form action="${addTeamMemberUrl}" method="post" modelAttribute="TeamMemberForm" style="display:inline;">
                <form:hidden path="userId" value="${param.user_id}" />
                <form:hidden path="teamId" value="${teamId}" />
                <input type="submit" class="button" value="<spring:message code='team.member.add' htmlEscape='true' javaScriptEscape="true"/>"/>
            </form:form>
        </div>
    </div>
</div>
</body>
</html>