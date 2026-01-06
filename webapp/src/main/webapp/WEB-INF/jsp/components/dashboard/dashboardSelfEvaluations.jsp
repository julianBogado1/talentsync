<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/dashboard/dashboardSelfEvaluations.css"/>"/>
</head>
<body>
<div class="card self-eval-card">
    <div class="card-header">
        <h2 class="card-title"><spring:message code="dashboard.self-evals.today" htmlEscape="true"/></h2>
    </div>
    <div class ="self-eval-list">
    <c:choose>
        <c:when test="${user.pendingEvaluation == true}">
            <a href="<c:url value="/self_evaluation"/>" class="pending-evaluation-state">
                <div class="pending-evaluation-icon">
                    !
                </div>
                <div class="pending-evaluation-text">
                    <spring:message code="pending.self.evals" htmlEscape="true"/>
                </div>
                <div class="pending-evaluation-subtitle">
                    <spring:message code="pending.self.evals.click" htmlEscape="true"/>
                </div>
            </a>
        </c:when>
        <c:otherwise>
            <div class="empty-state-success">
                <div class="empty-state-success-icon">
                    ✓
                </div>
                <div class="empty-state-success-text">
                    <spring:message code="room.no.self-evals.relax" htmlEscape="true"/>
                </div>
                <div class="empty-state-success-subtitle">
                    <spring:message code="room.no.self-evals" htmlEscape="true"/>
                </div>
            </div>
        </c:otherwise>
    </c:choose>
    </div>
</div>
</body>
</html>
