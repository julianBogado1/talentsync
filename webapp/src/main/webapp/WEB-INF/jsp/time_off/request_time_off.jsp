<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<html>
<head>
    <title><spring:message code="vacation.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/table.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/horForm.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/time_off.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<main>
    <section class="booking-container">
        <div class="header">
            <h1 class="title"><spring:message code="vacation.body.title" htmlEscape="true" javaScriptEscape="true"/></h1>
        </div>
        <section class="row-container">
            <!-- Vacation Forms -->
            <section class="column-container">
                <div class="form">
                    <c:url value="/user/request_time_off" var="submitUrl"/>
                    <form:form modelAttribute="vacationsForm" method="post" action="${submitUrl}" class="form">
                        <div class="form-group">
                            <div class="form-fields">
                                <form:label path="fromDate">
                                    <div class="form-label-text">
                                        <spring:message code="vacation.form.fromDate" htmlEscape="true" javaScriptEscape="true"/>
                                    </div>
                                    <spring:message code="event.placeholder.dateFormat" htmlEscape="true" javaScriptEscape="true" var="datePlaceholder"/>

                                    <form:input path="fromDate" type="date" placeholder="${datePlaceholder}" cssClass="form-select"
                                                cssErrorClass="form-input form-input-error" id="dateFrom" onchange="updateCalendar()" style="color: var(--color-text-primary); background-color: var(--color-bg-primary); color-scheme: dark;"/>
                                </form:label>

                                <form:errors path="fromDate" cssClass="error" element="p"/>
                            </div>
                            <div class="form-fields">
                                <form:label path="toDate">
                                    <div class="form-label-text">
                                        <spring:message code="vacation.form.toDate" htmlEscape="true" javaScriptEscape="true"/>
                                    </div>
                                    <spring:message code="event.placeholder.dateFormat" htmlEscape="true" javaScriptEscape="true" var="datePlaceholder"/>

                                    <form:input path="toDate" type="date" placeholder="${datePlaceholder}" cssClass="form-select"
                                                cssErrorClass="form-input form-input-error" id="dateTo" onchange="updateCalendar()" style="color: var(--color-text-primary); background-color: var(--color-bg-primary); color-scheme: dark;"/>
                                </form:label>
                                <form:errors path="toDate" cssClass="error" element="p"/>
                            </div>
                            <div class="global-error">
                                <form:errors path="" cssClass="error" element="p"/>
                            </div>
                            <div class="button-wrapper">
                                <input type="submit"
                                       value="<spring:message code="vacation.form.submitButton" htmlEscape="true" javaScriptEscape="true"/>"
                                       class="button"/>
                            </div>
                    </form:form>
                    </div>
                </div>
                <h5><spring:message code="vacation.calendar.info" htmlEscape="true" javaScriptEscape="true"/></h5>
                <div class="calendar-container">
                    <jsp:include page="../components/calendar.jsp"/>
                </div>


            </section>

             <section class="column-container">
                <h2 class="subtitle"><spring:message code="vacation.card.title" htmlEscape="true" javaScriptEscape="true"/></h2>
                <div class ="vacations-container">
                    <c:choose>
                        <c:when test="${not empty currentUserVacationsList}">
                            <jsp:include page="../components/vacationCard.jsp" />
                            <div class="pagination-container">
                                <jsp:include page="../components/pagination_item.jsp">
                                    <jsp:param name="total_pages" value="${total_pages}"/>
                                    <jsp:param name="item_per_page" value="${items_per_page}"/>
                                    <jsp:param name="current_page" value="${current_page}"/>
                                    <jsp:param name="offset" value="page"/>
                                    <jsp:param name="size" value="size"/>
                                </jsp:include>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="table-card-empty">
                                <p><spring:message code="vacation.card.empty" htmlEscape="true" javaScriptEscape="true"/></p>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </section>
        </section>
    </section>
</main>
    <script>
        function updateCalendar() {
            const dateFrom = document.getElementById('dateFrom').value;
            const dateTo = document.getElementById('dateTo').value;

            if (dateFrom && dateTo) {
                if (typeof highlightDateRange === 'function') {
                    highlightDateRange(dateFrom, dateTo);
                }
            }
        }
    </script>
</body>
</html>
