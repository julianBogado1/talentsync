<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/events.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<section>
    <div class="event-list-wrapper">
        <div>
            <h1 class="page-title"><spring:message code="announcements.header" htmlEscape="true"/> </h1>
            <div class="events-card">
                <c:forEach items="${announcements}" var="announcement">
                    <div>
                        <jsp:include page="../components/announcementCard.jsp">
                            <jsp:param name="announcementTitle" value="${announcement.title}"/>
                            <jsp:param name="announcementDescription" value="${announcement.description}"/>
                            <jsp:param name="date" value="${announcement.getFormattedDate()}"/>
                        </jsp:include>
                    </div>
                </c:forEach>
            </div>
            <div class="pagination-container">
                <jsp:include page="../components/pagination_item.jsp">
                    <jsp:param name="total_pages" value="${announcementsTotalSize}"/>
                    <jsp:param name="item_per_page" value="${size}"/>
                    <jsp:param name="current_page" value="${currentPage}"/>
                    <jsp:param name="offset" value="page"/>
                    <jsp:param name="size" value="size"/>
                </jsp:include>
            </div>
        </div>
    </div>
</section>
</body>
</html>
