<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><spring:message code="header.selfeval" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/self-evals/wizard.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/self-evals/progress-bar.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/self-evals/question-step.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/self-evals/navigation.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/self-evaluation-wizard.css"/>"/>
</head>
<body>
<main class="wizard-container">
    <div class="wizard-wrapper">

        <c:choose>
            <c:when test="${user.pendingEvaluation == true}">
                <header class="wizard-header">
                    <h1 class="wizard-title">
                        <spring:message code="header.selfeval" htmlEscape="true"/>
                    </h1>
                    <div class="progress-container">
                        <div class="progress-bar">
                            <div class="progress-fill" id="progressFill"></div>
                        </div>
                        <div class="progress-text">
                            <span id="currentStep">1</span> / <span id="totalSteps">6</span>
                        </div>
                    </div>
                </header>

                <div class="wizard-content">
                    <c:url value="/self_evaluation" var="submitUrl"/>
                    <form:form modelAttribute="selfEvaluationForm" method="post" action="${submitUrl}" class="wizard-form" id="wizardForm">

                        <div class="wizard-step active" data-step="1">
                            <div class="step-content">
                                <div class="step-icon performance-icon"></div>
                                <h2 class="step-title">
                                    <spring:message code="se.performance.title" javaScriptEscape="true" htmlEscape="true"/>
                                </h2>
                                <div class="step-description">
                                    <spring:message code="se.performance.subtitle" javaScriptEscape="true" htmlEscape="true"/>
                                </div>
                                <div class="options-grid">
                                    <c:forEach begin="1" end="5" var="i">
                                        <label class="option-card">
                                            <form:radiobutton path="performanceScore" value="${i}" cssClass="option-input"/>
                                            <div class="option-content">
                                                <div class="option-number"><c:out value="${i}"/></div>
                                                <div class="option-text">
                                                    <spring:message code="se.performance.${i}" javaScriptEscape="true" htmlEscape="true"/>
                                                </div>
                                            </div>
                                        </label>
                                    </c:forEach>
                                </div>
                                <form:errors path="performanceScore" cssClass="step-error" element="div"/>
                            </div>
                        </div>

                        <div class="wizard-step" data-step="2">
                            <div class="step-content">
                                <div class="step-icon focus-icon"></div>
                                <h2 class="step-title">
                                    <spring:message code="se.focus.title" javaScriptEscape="true" htmlEscape="true"/>
                                </h2>
                                <div class="step-description">
                                    <spring:message code="se.focus.subtitle" javaScriptEscape="true" htmlEscape="true"/>
                                </div>
                                <div class="options-grid">
                                    <c:forEach begin="1" end="5" var="i">
                                        <label class="option-card">
                                            <form:radiobutton path="focusScore" value="${i}" cssClass="option-input"/>
                                            <div class="option-content">
                                                <div class="option-number"><c:out value="${i}"/></div>
                                                <div class="option-text">
                                                    <spring:message code="se.focus.${i}" javaScriptEscape="true" htmlEscape="true"/>
                                                </div>
                                            </div>
                                        </label>
                                    </c:forEach>
                                </div>
                                <form:errors path="focusScore" cssClass="step-error" element="div"/>
                            </div>
                        </div>

                        <div class="wizard-step" data-step="3">
                            <div class="step-content">
                                <div class="step-icon communication-icon"></div>
                                <h2 class="step-title">
                                    <spring:message code="se.communication.title" javaScriptEscape="true" htmlEscape="true"/>
                                </h2>
                                <div class="step-description">
                                    <spring:message code="se.communication.subtitle" javaScriptEscape="true" htmlEscape="true"/>
                                </div>
                                <div class="options-grid">
                                    <c:forEach begin="1" end="5" var="i">
                                        <label class="option-card">
                                            <form:radiobutton path="communicationScore" value="${i}" cssClass="option-input"/>
                                            <div class="option-content">
                                                <div class="option-number"><c:out value="${i}"/></div>
                                                <div class="option-text">
                                                    <spring:message code="se.communication.${i}" javaScriptEscape="true" htmlEscape="true"/>
                                                </div>
                                            </div>
                                        </label>
                                    </c:forEach>
                                </div>
                                <form:errors path="communicationScore" cssClass="step-error" element="div"/>
                            </div>
                        </div>

                        <div class="wizard-step" data-step="4">
                            <div class="step-content">
                                <div class="step-icon initiative-icon"></div>
                                <h2 class="step-title">
                                    <spring:message code="se.initiative.title" javaScriptEscape="true" htmlEscape="true"/>
                                </h2>
                                <div class="step-description">
                                    <spring:message code="se.initiative.subtitle" javaScriptEscape="true" htmlEscape="true"/>
                                </div>
                                <div class="options-grid">
                                    <c:forEach begin="1" end="5" var="i">
                                        <label class="option-card">
                                            <form:radiobutton path="initiativeScore" value="${i}" cssClass="option-input"/>
                                            <div class="option-content">
                                                <div class="option-number"><c:out value="${i}"/></div>
                                                <div class="option-text">
                                                    <spring:message code="se.initiative.${i}" javaScriptEscape="true" htmlEscape="true"/>
                                                </div>
                                            </div>
                                        </label>
                                    </c:forEach>
                                </div>
                                <form:errors path="initiativeScore" cssClass="step-error" element="div"/>
                            </div>
                        </div>

                        <div class="wizard-step" data-step="5">
                            <div class="step-content">
                                <div class="step-icon learning-icon"></div>
                                <h2 class="step-title">
                                    <spring:message code="se.learning.title" javaScriptEscape="true" htmlEscape="true"/>
                                </h2>
                                <div class="step-description">
                                    <spring:message code="se.learning.subtitle" javaScriptEscape="true" htmlEscape="true"/>
                                </div>
                                <div class="options-grid">
                                    <c:forEach begin="1" end="5" var="i">
                                        <label class="option-card">
                                            <form:radiobutton path="learningScore" value="${i}" cssClass="option-input"/>
                                            <div class="option-content">
                                                <div class="option-number"><c:out value="${i}"/></div>
                                                <div class="option-text">
                                                    <spring:message code="se.learning.${i}" javaScriptEscape="true" htmlEscape="true"/>
                                                </div>
                                            </div>
                                        </label>
                                    </c:forEach>
                                </div>
                                <form:errors path="learningScore" cssClass="step-error" element="div"/>
                            </div>
                        </div>

                        <div class="wizard-step" data-step="6">
                            <div class="step-content">
                                <div class="step-icon climate-icon"></div>
                                <h2 class="step-title">
                                    <spring:message code="se.climate.title" javaScriptEscape="true" htmlEscape="true"/>
                                </h2>
                                <div class="step-description">
                                    <spring:message code="se.climate.subtitle" javaScriptEscape="true" htmlEscape="true"/>
                                </div>
                                <div class="options-grid climate-grid">
                                    <c:forEach begin="1" end="10" var="i">
                                        <label class="option-card compact">
                                            <form:radiobutton path="climateScore" value="${i}" cssClass="option-input"/>
                                            <div class="option-content">
                                                <div class="option-number"><c:out value="${i}"/></div>
                                                <div class="option-text">
                                                    <spring:message code="se.climate.${i}" javaScriptEscape="true" htmlEscape="true"/>
                                                </div>
                                            </div>
                                        </label>
                                    </c:forEach>
                                </div>
                                <form:errors path="climateScore" cssClass="step-error" element="div"/>
                            </div>
                        </div>

                    </form:form>
                </div>

                <footer class="wizard-navigation">
                    <button type="button" class="nav-button secondary" id="prevBtn" disabled>
                        <span class="nav-icon prev-icon"></span>
                        <spring:message code="se.previous" javaScriptEscape="true" htmlEscape="true"/>
                    </button>

                    <div class="nav-dots">
                        <c:forEach begin="1" end="6" var="i">
                            <button type="button" class="nav-dot ${i == 1 ? 'active' : ''}" data-step="<c:out value='${i}'/>"></button>
                        </c:forEach>
                    </div>

                    <button type="button" class="nav-button primary" id="nextBtn">
                        <spring:message code="se.next" javaScriptEscape="true" htmlEscape="true"/>
                        <span class="nav-icon next-icon"></span>
                    </button>

                    <button type="submit" class="nav-button primary" id="submitBtn" style="display: none;" form="wizardForm">
                        <span class="nav-icon submit-icon"></span>
                        <spring:message code='selfevaluation.form.submitButton' htmlEscape='true'/>
                    </button>
                </footer>

            </c:when>
            <c:otherwise>
                <div class="message-container">
                    <div class="info-message">
                        <div class="message-icon"></div>
                        <p class="message-text">
                            <spring:message code="se.notpending" javaScriptEscape="true" htmlEscape="true"/>
                        </p>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>

    </div>
</main>

<script src="<c:url value="/resources/js/pages/wizard.js"/>"></script>
</body>
</html>