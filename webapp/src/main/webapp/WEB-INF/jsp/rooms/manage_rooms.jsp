<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<html>
<head>
    <meta charset="UTF-8">
    <script src="<c:url value="https://cdn.tailwindcss.com"/> "></script>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/pages/enteprise.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/button"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/utilities/error.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
<script src="<c:url value="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"/> "></script>
<main>
    <div class="rooms-card">
        <h2 class="text-2xl subtitle"><spring:message code="manageRooms.roomsTitle"/></h2>
        <div class="rooms-list">
            <c:forEach items="${rooms}" var="room">
                <div class="card-container">
                    <jsp:include page="../components/RoomCard.jsp">
                        <jsp:param name="id" value="${room.id}"/>
                        <jsp:param name="name" value="${room.name}"/>
                        <jsp:param name="capacity" value="${room.capacity}"/>
                        <jsp:param name="building" value="${room.building}"/>
                        <jsp:param name="floor" value="${room.floor}"/>
                    </jsp:include>
                </div>
            </c:forEach>
        </div>
        <div class="pagination-container">
            <jsp:include page="../components/pagination_item.jsp">
                <jsp:param name="total_pages" value="${roomTotalSize}"/>
                <jsp:param name="item_per_page" value="${roomSize}"/>
                <jsp:param name="current_page" value="${roomCurrentPage}"/>
                <jsp:param name="offset" value="roomPage"/>
                <jsp:param name="size" value="roomSize"/>
            </jsp:include>
        </div>
        <div class="center-button" >
            <a href="<c:url value="/hr/rooms/createroom" />" class="button">
                <spring:message code="manageRooms.addRooms"/>
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="w-5 h-5 inline-block">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M16.862 4.487l1.687-1.688a1.875 1.875 0 112.652 2.652L6.832 19.82a4.5 4.5 0 01-1.897 1.13l-2.685.8.8-2.685a4.5 4.5 0 011.13-1.897L16.863 4.487zM16.862 4.487L19.5 7.125" />
                </svg>
            </a>
        </div>
    </div>
</main>
</body>
</html>