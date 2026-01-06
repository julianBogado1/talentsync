<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><spring:message code="header.manage.selfeval" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/dashboard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/self-evals/evaluation-management.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/self-evals/statistics-cards.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/self-evals/evaluation-list.css"/>"/>
</head>
<body>
<div class="dashboard">

    <div class="search-header">
        <div class="search-header-content">
            <div class="header-text">
                <h1 class="search-title">
                    <spring:message code="header.manage.selfeval" htmlEscape="true"/>
                </h1>
                <p class="search-subtitle">
                    <spring:message code="se.dashboard.header.manage.selfeval" htmlEscape="true"/>
                </p>
            </div>
        </div>
    </div>

    <div class="dashboard-grid evaluation-grid">

        <div class="card management-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="se.dashboard.management.card.title" htmlEscape="true"/>
                </h2>
            </div>
            <div class="management-actions">
                <c:url value="/hr/request_evaluations" var="requestSelfEvalUrl"/>
                <c:url value="/hr/cancel_evaluations" var="cancelSelfEvalUrl"/>

                <a href="${requestSelfEvalUrl}" class="action-button primary">
                    <div class="action-icon request-icon"></div>
                    <div class="action-content">
                        <span class="action-title"><spring:message code="se.dashboard.management.request.title" htmlEscape="true"/></span>
                        <span class="action-description"><spring:message code="se.dashboard.management.request.description" htmlEscape="true"/></span>
                    </div>
                </a>

                <a href="${cancelSelfEvalUrl}" class="action-button secondary">
                    <div class="action-icon cancel-icon"></div>
                    <div class="action-content">
                        <span class="action-title"><spring:message code="se.dashboard.management.cancel.title" htmlEscape="true"/></span>
                        <span class="action-description"><spring:message code="se.dashboard.management.cancel.description" htmlEscape="true"/></span>
                    </div>
                </a>
            </div>
        </div>

        <c:if test="${selfEvaluations==null}">
            <spring:message code="se.notcompleted" htmlEscape="true"/>
        </c:if>

        <div class="card statistics-card">
            <div class="card-header">
                <h2 class="card-title"><spring:message code="se.stats" htmlEscape="true"/></h2>
            </div>
            <div class="statistics-grid">
                <div class="stat-item">
                    <div class="stat-circle">
                        <div class="stat-value">
                            <fmt:formatNumber value="${stats.performance}" type="number" maxFractionDigits="2" />
                            <span class="stat-max"><spring:message code="se.overfive" htmlEscape="true"/></span>
                        </div>
                    </div>
                    <div class="stat-label"><spring:message code="se.dashboard.stat.avg.performance" htmlEscape="true"/></div>
                </div>

                <div class="stat-item">
                    <div class="stat-circle">
                        <div class="stat-value">
                            <fmt:formatNumber value="${stats.focus}" type="number" maxFractionDigits="2" />
                            <span class="stat-max"><spring:message code="se.overfive" htmlEscape="true"/></span>
                        </div>
                    </div>
                    <div class="stat-label"><spring:message code="se.dashboard.stat.avg.focus" htmlEscape="true"/></div>
                </div>

                <div class="stat-item">
                    <div class="stat-circle">
                        <div class="stat-value">
                            <fmt:formatNumber value="${stats.communication}" type="number" maxFractionDigits="2" />
                            <span class="stat-max"><spring:message code="se.overfive" htmlEscape="true"/></span>
                        </div>
                    </div>
                    <div class="stat-label"><spring:message code="se.dashboard.stat.avg.communication" htmlEscape="true"/></div>
                </div>

                <div class="stat-item">
                    <div class="stat-circle">
                        <div class="stat-value">
                            <fmt:formatNumber value="${stats.initiative}" type="number" maxFractionDigits="2" />
                            <span class="stat-max"><spring:message code="se.overfive" htmlEscape="true"/></span>
                        </div>
                    </div>
                    <div class="stat-label"><spring:message code="se.dashboard.stat.avg.initiative" htmlEscape="true"/></div>
                </div>

                <div class="stat-item">
                    <div class="stat-circle">
                        <div class="stat-value">
                            <fmt:formatNumber value="${stats.learning}" type="number" maxFractionDigits="2" />
                            <span class="stat-max"><spring:message code="se.overfive" htmlEscape="true"/></span>
                        </div>
                    </div>
                    <div class="stat-label"><spring:message code="se.dashboard.stat.avg.learning" htmlEscape="true"/></div>
                </div>

                <div class="stat-item">
                    <div class="stat-circle">
                        <div class="stat-value">
                            <fmt:formatNumber value="${stats.climate}" type="number" maxFractionDigits="2" />
                            <span class="stat-max"><spring:message code="se.overten" htmlEscape="true"/></span>
                        </div>
                    </div>
                    <div class="stat-label"><spring:message code="se.dashboard.stat.avg.climate" htmlEscape="true"/></div>
                </div>
            </div>
        </div>

        <div class="card evaluations-card">
            <div class="card-header">
                <h2 class="card-title">
                    <spring:message code="se.dashboard.header.selfevals.area" htmlEscape="true" javaScriptEscape="true"/>
                </h2>
                <a href="<c:url value='/hr/selfevaluations'/>" class="card-count"><spring:message code="se.dashboard.header.selfevals.goto.team" htmlEscape="true"/></a>

            </div>
            <c:choose>
                <c:when test="${not empty selfEvaluations}">
                    <div class="evaluations-list">
                        <c:forEach items="${selfEvaluations}" var="se">
                            <div class="evaluation-item">
                                <div class="evaluation-header">
                                    <div class="user-info">
                                        <div class="user-details">
                                            <span class="eval-date"><c:out value="${se.userArea}"/></span>
                                        </div>
                                    </div>
                                </div>

                                <div class="evaluation-scores">
                                    <div class="score-row">
                                        <div class="score-item">
                                            <span class="score-label"><spring:message code="se.dashboard.eval.score.performance" htmlEscape="true"/></span>
                                            <span class="score-value"><c:out value="${se.performance}"/><spring:message code="se.overfive" htmlEscape="true"/></span>
                                        </div>
                                        <div class="score-item">
                                            <span class="score-label"><spring:message code="se.dashboard.eval.score.focus" htmlEscape="true"/></span>
                                            <span class="score-value"><c:out value="${se.focus}"/><spring:message code="se.overfive" htmlEscape="true"/></span>
                                        </div>
                                        <div class="score-item">
                                            <span class="score-label"><spring:message code="se.dashboard.eval.score.communication" htmlEscape="true"/></span>
                                            <span class="score-value"><c:out value="${se.communication}"/><spring:message code="se.overfive" htmlEscape="true"/></span>
                                        </div>
                                    </div>
                                    <div class="score-row">
                                        <div class="score-item">
                                            <span class="score-label"><spring:message code="se.dashboard.eval.score.initiative" htmlEscape="true"/></span>
                                            <span class="score-value"><c:out value="${se.initiative}"/><spring:message code="se.overfive" htmlEscape="true"/></span>
                                        </div>
                                        <div class="score-item">
                                            <span class="score-label"><spring:message code="se.dashboard.eval.score.learning" htmlEscape="true"/></span>
                                            <span class="score-value"><c:out value="${se.learning}"/><spring:message code="se.overfive" htmlEscape="true"/></span>
                                        </div>
                                        <div class="score-item">
                                            <span class="score-label"><spring:message code="se.dashboard.eval.score.climate" htmlEscape="true"/></span>
                                            <span class="score-value"><c:out value="${se.climate}"/>/<spring:message code="se.overten" htmlEscape="true"/></span>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <div class="pagination-container">
                        <jsp:include page="../components/pagination_item.jsp">
                            <jsp:param name="total_pages" value="${selfEvaluationsTotalSize}" />
                            <jsp:param name="item_per_page" value="${selfEvaluationsSize}" />
                            <jsp:param name="current_page" value="${selfEvaluationCurrentPage}" />
                            <jsp:param name="offset" value="selfEvaluationsPage"/>
                            <jsp:param name="size" value="selfEvaluationsSize" />
                        </jsp:include>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <div class="empty-icon"></div>
                        <p class="empty-message">
                            <spring:message code="se.notcompleted" htmlEscape="true" javaScriptEscape="true"/>
                        </p>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>
</body>
</html>