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
<div class="team-card">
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
        </div>

        <div class="team-card-team-info">
            <div class="team-info-item">
                <svg xmlns="http://www.w3.org/2000/svg" class="team-team-info-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z" />
                    <polyline points="14,2 14,8 20,8" />
                    <line x1="16" x2="8" y1="13" y2="13" />
                    <line x1="16" x2="8" y1="17" y2="17" />
                    <polyline points="10,9 9,9 8,9" />
                </svg>
                <p class="team-info-text"><c:out value="${param.team_description}" escapeXml="true"/></p>
            </div>
        </div>
    </div>
</div>
</body>
</html>
