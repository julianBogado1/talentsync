<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/dashboard/dashboardTeams.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/dashboardTeamCard.css"/>"/>
</head>
<body>
<div class="card team-card">
    <div class="card-header">
        <h2 class="card-title"><spring:message code="dashboard.teams.today" htmlEscape="true"/></h2>
    </div>
    <c:choose>
        <c:when test="${not empty teams}">
            <div class = "team-list">
                <jsp:include page="../profile/userTeamList.jsp" />
            </div>
            <div class="pagination-container">
                <jsp:include page="../pagination_item.jsp">
                    <jsp:param name="total_pages" value="${teamsTotalSize}"/>
                    <jsp:param name="item_per_page" value="${teamsSize}"/>
                    <jsp:param name="current_page" value="${teamsCurrentPage}"/>
                    <jsp:param name="previousParams" value="reservedRoomsPage=${reservedRoomsCurrentPage}&reservedRoomsSize=${reservedRoomsSize}&"/>
                    <jsp:param name="offset" value="teamsPage"/>
                    <jsp:param name="size" value="teamsSize"/>
                </jsp:include>
            </div>
        </c:when>
        <c:otherwise>
            <div class="team-empty-state">
                <div class="team-empty-icon-container">
                    <div class="team-empty-main-icon">
                        👥
                    </div>
                    <div class="team-empty-member-icon">👤</div>
                    <div class="team-empty-member-icon">👤</div>
                    <div class="team-empty-member-icon">👤</div>
                    <div class="team-empty-member-icon">👤</div>
                </div>
                <div class="team-empty-text">
                    <spring:message code="room.no.teams" htmlEscape="true"/>
                </div>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
