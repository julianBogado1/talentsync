<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="reservation.title" htmlEscape="true" javaScriptEscape="true"/> </title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/pages/reservations.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/table.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/button.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/modules/formBasics.css"/>"/>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
    <section>
        <div class ="search-header">
            <div class="search-header-content">
                <div class="header-text">
                    <h1 class="search-title">
                        <spring:message code="reservation.title" htmlEscape="true" javaScriptEscape="true"/>
                    </h1>
                </div>
            </div>
        </div>
        <div class="search-controls">
            <c:url value="/user/rooms/findavailable" var="findAvailableUrl" >
                <c:param name="email" value="${reservationForm.email}"/>
                <c:param name="enterpriseId" value="${reservationForm.enterpriseId}"/>
            </c:url>
            <form:form action="${findAvailableUrl}" method="get" modelAttribute="searchForm" cssClass="search-form">
                <div class="search-form-grid">
                    <div class="form-group">
                        <form:label path="from" class="form-label">
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                <rect x="3" y="4" width="18" height="18" rx="2" ry="2"/>
                                <line x1="16" y1="2" x2="16" y2="6"/>
                                <line x1="8" y1="2" x2="8" y2="6"/>
                                <line x1="3" y1="10" x2="21" y2="10"/>
                            </svg>
                            <spring:message code="reservation.from" htmlEscape="true" javaScriptEscape="true"/>
                        </form:label>
                        <form:input path="from" type="datetime-local"  class="form-input" style="color: var(--color-text-primary); background-color: var(--color-bg-primary); color-scheme: dark;"/>
                        <form:errors path="from" cssClass="error" element="p"/>
                    </div>
                    <div class="form-group">
                        <form:label path="bookedMinutes" class="form-label">
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                <circle cx="12" cy="12" r="10"/>
                                <polyline points="12 6 12 12 16 14"/>
                            </svg>
                            <spring:message code="event.form.timeFrame" javaScriptEscape="true" htmlEscape="true"/>
                        </form:label>

                        <form:select path="bookedMinutes" class="form-select">
                                <form:option value="15"><spring:message code="event.form.15min" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="30"><spring:message code="event.form.30min" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="45"><spring:message code="event.form.45min" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="60"><spring:message code="event.form.1hour" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="180"><spring:message code="event.form.3hours" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="480"><spring:message code="event.form.8hours" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="720"><spring:message code="event.form.12hours" javaScriptEscape="true" htmlEscape="true"/></form:option>
                                <form:option value="1440"><spring:message code="event.form.1day" javaScriptEscape="true" htmlEscape="true"/></form:option>
                            </form:select>
                        <form:errors path="bookedMinutes" cssClass="error" element="p"/>
                    </div>
                    <div class="form-group">
                        <form:label path="building" class="form-label" >
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                <path d="M3 21V7a2 2 0 0 1 2-2h3v16"/>
                                <path d="M9 3h6v18"/>
                                <path d="M16 13h3a2 2 0 0 1 2 2v6"/>
                                <path d="M13 21V3"/>
                                <path d="M9 12h.01"/>
                                <path d="M9 16h.01"/>
                            </svg>

                            <spring:message code="reservation.building" htmlEscape="true" javaScriptEscape="true"/>
                        </form:label>
                        <form:select path="building" class="form-select">
                            <c:forEach items="${buildingList}" var="building">
                                <form:option value="${building}" htmlEscape="true">
                                    <c:out value="${building}" escapeXml="true"/>
                                </form:option>
                            </c:forEach>
                        </form:select>

<%--                        <form:select path="building" items="${buildingList}" class="form-select"/>--%>
                        <form:errors path="building" cssClass="error" element="p"/>
                    </div>
                    <div class="form-group">
                        <div class="form-label">
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                <path d="M3 7v13"/>
                                <path d="M21 7v13"/>
                                <path d="M3 14h18"/>
                                <path d="M7 10h2a2 2 0 0 1 2 2v2"/>
                                <path d="M15 10h2a2 2 0 0 1 2 2v2"/>
                            </svg>
                            <spring:message code="amenities.label" htmlEscape="true" />
                        </div>
                        <jsp:include page="../components/amenityMultiSelector.jsp">
                            <jsp:param name="user_id" value="${user_id}"/>
                            <jsp:param name="enterprise_id" value="${param.id}"/>
                        </jsp:include>
                    </div>
                    <div class="form-group">
                        <input type="submit" class="button" style="margin-top: 1.875rem;" value="<spring:message code="reservation.findAvailable" htmlEscape="true" javaScriptEscape="true"/>"/>
                    </div>
                </div>
                <div id="selected-amenities-inputs"></div>
            </form:form>

            <h2 class="section-header"><spring:message code="reservation.availableRooms" htmlEscape="true" javaScriptEscape="true"/></h2>
            <div class="table container">
                <table class="table">
                    <thead>
                    <tr>
                        <th><spring:message code="reservation.table.name" htmlEscape="true" javaScriptEscape="true"/></th>
                        <th><spring:message code="reservation.table.building" htmlEscape="true" javaScriptEscape="true"/></th>
                        <th><spring:message code="reservation.table.floor" htmlEscape="true" javaScriptEscape="true"/></th>
                        <th><spring:message code="reservation.table.capacity" htmlEscape="true" javaScriptEscape="true"/></th>
                        <th><spring:message code="reservation.table.action" htmlEscape="true" javaScriptEscape="true"/></th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${availableRooms}" var="room">
                        <tr>
                            <td><c:out value="${room.name}" escapeXml="true"/></td>
                            <td><c:out value="${room.building}" escapeXml="true"/></td>
                            <td><c:out value="${room.floor}" escapeXml="true"/></td>
                            <td><c:out value="${room.capacity}" escapeXml="true"/></td>
                            <td>
                                <c:url var="makeReservationUrl" value="/user/rooms/makereservation">
                                    <c:param name="email" value="${reservationForm.email}"/>
                                    <c:param name="enterpriseId" value="${reservationForm.enterpriseId}"/>
                                </c:url>
                                <form:form action="${makeReservationUrl}" method="post" modelAttribute="reservationForm" style="display:inline;">
                                    <input type="hidden" name="from" value="${searchForm.from}" />
                                    <input type="hidden" name="to" value="${searchForm.to}" />
                                    <input type="hidden" name="building" value="${searchForm.building}" />
                                    <form:hidden path="floor" value="${room.floor}" />
                                    <form:hidden path="name" value="${room.name}" />
                                    <input type="submit" class="button" value="<spring:message code='reservation.reserve' htmlEscape='true' javaScriptEscape="true"/>"/>
                                </form:form>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
            <c:if test="${availableRooms==null || availableRooms.isEmpty()}">
                <div class="empty-state">
                    <div class="empty-state-icon">
                        <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                            <path d="M3 21V3h18v18" />
                            <path d="M14 12h.01" />
                        </svg>
                    </div>
                    <p class="empty-state-text">
                        <spring:message code="reservation.table.empty" htmlEscape="true" javaScriptEscape="true"/>
                    </p>
                </div>
            </c:if>
        </div>
        <div class="pagination-container">
            <jsp:include page="../components/pagination_item.jsp">
                <jsp:param name="total_pages" value="${roomsTotalSize}"/>
                <jsp:param name="item_per_page" value="${roomsSize}"/>
                <jsp:param name="current_page" value="${roomsCurrentPage}"/>
                <jsp:param name="offset" value="reservedRoomsPage"/>
                <jsp:param name="size" value="reservedRoomsSize"/>
                <jsp:param name="previousParams" value="${previousParams}&"/>
            </jsp:include>
        </div>
    </section>
    <jsp:include page="../components/roomStatistics.jsp"/>
</body>
</html>
