<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <title><spring:message code="home.title" htmlEscape="true"/></title>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
    <link href="<c:url value="/resources/css/pages/dashboard.css"/>" rel="stylesheet" type="text/css"/>
</head>
<body>
<div class="dashboard">

    <jsp:include page="../components/dashboard/dashboardHeader.jsp">
        <jsp:param name="username" value="${username}" />
    </jsp:include>

    <div class="dashboard-grid">
        <jsp:include page="../components/topAnnouncements.jsp" />

        <jsp:include page="../components/dashboard/dashboardBirthday.jsp" />

        <jsp:include page="../components/dashboard/dashboardTeams.jsp" />

        <jsp:include page="../components/dashboard/dashboardSelfEvaluations.jsp"/>

        <jsp:include page="../components/dashboard/dashboardReservations.jsp" />

        <jsp:include page="../components/dashboard/dashboardEvents.jsp" />

        <jsp:include page="../components/dashboard/dashboardInfo.jsp" />
    </div>
</div>
<script src="<c:url value='/resources/js/pages/dashboard.js' />"></script>
</body>
</html>
