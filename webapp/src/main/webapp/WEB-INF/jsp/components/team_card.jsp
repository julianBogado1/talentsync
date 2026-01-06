<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/teamCard.css"/>"/>
</head>
<body>
<div class="team-card" onclick="window.location.href='<spring:url value="/manager/team/{teamId}" htmlEscape="true"><spring:param name="teamId" value="${param.team_id}"/></spring:url>'">
    <div class="team-card-content">
        <div class="team-card-header">
            <div class="team-card-title">
                <h3 class="team-name"><c:out value="${param.team_name}" escapeXml="true"/></h3>
                <p class="team-member-count">
                    <c:choose>
                        <c:when test="${param.participant_count == 1}">
                            <spring:message code="teamCard.member.count.singular" arguments="${param.participant_count}" htmlEscape="true" javaScriptEscape="true"/>
                        </c:when>
                        <c:otherwise>
                            <spring:message code="teamCard.member.count.plural" arguments="${param.participant_count}" htmlEscape="true" javaScriptEscape="true"/>
                        </c:otherwise>
                    </c:choose>
                </p>
            </div>
            <div class="team-icon-wrapper">
                <div class="team-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M18 18.72a9.094 9.094 0 003.741-.479 3 3 0 00-4.682-2.72m.94 3.198l.001.031c0 .225-.012.447-.037.666A11.944 11.944 0 0112 21c-2.17 0-4.207-.576-5.963-1.584A6.062 6.062 0 016 18.719m12 0a5.971 5.971 0 00-.941-3.197m0 0A5.995 5.995 0 0012 12.75a5.995 5.995 0 00-5.058 2.772m0 0a3 3 0 00-4.681 2.72 8.986 8.986 0 003.74.477m.94-3.197a5.971 5.971 0 00-.94 3.197M15 6.75a3 3 0 11-6 0 3 3 0 016 0zm6 3a2.25 2.25 0 11-4.5 0 2.25 2.25 0 014.5 0zm-13.5 0a2.25 2.25 0 11-4.5 0 2.25 2.25 0 014.5 0z" />
                    </svg>
                </div>
                <span class="team-status-indicator active"></span>
            </div>
        </div>

        <div class="team-card-info">
            <div class="info-item">
                <svg xmlns="http://www.w3.org/2000/svg" class="team-info-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z" />
                    <polyline points="14,2 14,8 20,8" />
                    <line x1="16" x2="8" y1="13" y2="13" />
                    <line x1="16" x2="8" y1="17" y2="17" />
                    <polyline points="10,9 9,9 8,9" />
                </svg>
                <p class="info-text"><c:out value="${param.team_description}" escapeXml="true"/></p>
            </div>
        </div>
    </div>
</div>
</body>
</html>
