<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="teamDashboard.title" arguments="${team.teamName}" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/dashboard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/teamDashboard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/userCard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/userList.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<div class="dashboard">
    <div class="dashboard-header">
        <div>
            <h1 class="greeting">${team.teamName}</h1>
            <p class="team-description">${team.teamDescription}</p>
        </div>
        <div>
            <form action="<c:url value='/manager/team/${team_id}/delete'/>" method="post" class="delete-form">
                <button type="submit" class="btn-dlt">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="icon">
                        <path stroke-linecap="round" stroke-linejoin="round" d="m19.5 8.25-1.5 12a2.25 2.25 0 0 1-2.25 2.25H8.25A2.25 2.25 0 0 1 6 20.25l-1.5-12m15 0V6a2.25 2.25 0 0 0-2.25-2.25H15m4.5 4.5H4.5m0 0V6A2.25 2.25 0 0 1 6.75 3.75H9M15 3.75h2.25A2.25 2.25 0 0 1 19.5 6v2.25M9 3.75V2.25a.75.75 0 0 1 .75-.75h4.5a.75.75 0 0 1 .75.75v1.5M9 10.5v6M15 10.5v6" />
                    </svg>
                    <spring:message code="teamDashboard.deleteTeam" htmlEscape="true" javaScriptEscape="true"/>
                </button>
            </form>
        </div>
        <div>
            <a href="<c:url value='/manager/team/${team_id}/add_member'/>" class="btn-dlt">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="icon">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M12 4.5v15m7.5-7.5h-15" />
                </svg>
                <spring:message code="teamDashboard.addMember" htmlEscape="true" javaScriptEscape="true"/>
            </a>
        </div>
    </div>

    <div class="dashboard-grid">
        <div class="card team-members-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="teamDashboard.teamMembers" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
            </div>
            <div class="team-members-content">
                <jsp:include page="../components/deleteUserList.jsp" />
            </div>
            <jsp:include page="../components/pagination_item.jsp">
                <jsp:param name="total_pages" value="${teamsTotalSize}"/>
                <jsp:param name="item_per_page" value="${teamsSize}"/>
                <jsp:param name="current_page" value="${teamsCurrentPage}"/>
                <jsp:param name="offset" value="userPage"/>
                <jsp:param name="size" value="userSize"/>
            </jsp:include>
        </div>
    </div>
</div>

</body>
</html>
