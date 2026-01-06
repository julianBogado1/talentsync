<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<html>
<head>
    <title><spring:message code="home.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
    <script src="<c:url value="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"/> "></script>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link href="<c:url value="/resources/css/pages/homePage.css"/>" rel="stylesheet" type="text/css"/>
    <link href="<c:url value="/resources/css/components/headerComponent.css"/>" rel="stylesheet" type="text/css"/>
    <link href="<c:url value="/resources/css/modules/loader.css"/>" rel="stylesheet" type="text/css"/>
    <link href="<c:url value="/resources/css/pages/events.css"/>" rel="stylesheet" type="text/css"/>
    <link href="<c:url value="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css"/>" rel="stylesheet" type="text/css"/>
</head>
<body>
<div class="page-content">
  <div class="flex h-full">
    <div class="homepage-content">
      <div>
        <c:if test="${events.size()<=0}">
            <div class="event-list-wrapper">
                <div class="events-card">
                  <a href="<c:url value="/events"/> ">
                    <h1 class="upcoming-events-title"><spring:message code="home.joinevents" htmlEscape="true" javaScriptEscape="true"/></h1>

                    <div class="img-container">
                      <img src="<c:url value="/resources/images/zzz.gif"/>" alt="Dynamic GIF" />
                    </div>
                  </a>
                </div>
            </div>
        </c:if>
        <c:if test="${events.size()>0}">
        <h2 class="upcoming-events-title">
          <spring:message code="home.userevents" htmlEscape="true" javaScriptEscape="true"/>
        </h2>
        <div class="event-list-wrapper">
          <div>
            <div class="events-card">
              <c:forEach items="${events}" var="event">
                <div>
                  <jsp:include page="../components/eventCard.jsp">
                    <jsp:param name="eventTitle" value="${event.title}"/>
                    <jsp:param name="eventDescription" value="${event.description}"/>
                    <jsp:param name="roomName" value="${event.room.name}"/>
                    <jsp:param name="building" value="${event.room.building}"/>
                    <jsp:param name="floor" value="${event.room.floor}"/>
                    <jsp:param name="from" value="${event.timeFrom}"/>
                    <jsp:param name="to" value="${event.timeTo}"/>
                    <jsp:param name="eventId" value="${event.id}"/>
                    <jsp:param name="showJoin" value="false"/>
                  </jsp:include>
                </div>
              </c:forEach>
            </div>
        </div>
        <a href="<c:url value="/events"/> "><spring:message code="home.events.seeall" htmlEscape="true" javaScriptEscape="true"/></a>
      </div>
      </c:if>


        <div class="card-container grid grid-cols-1 md:grid-cols-3 gap-4">
        <!-- Reservas -->
        <a href="<c:url value ="/user/rooms/makereservation" />">
          <div class="card bg-blue-600 text-white p-4 rounded shadow hover:bg-blue-700 transition">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none"
                 viewBox="0 0 24 24" stroke-width="1.5" stroke="white">
              <path stroke-linecap="round" stroke-linejoin="round"
                    d="M17.593 3.322c1.1.128 1.907 1.077 1.907 2.185V21L12 17.25 4.5 21V5.507c0-1.108.806-2.057 1.907-2.185a48.507 48.507 0 0 1 11.186 0Z"/>
            </svg>
            <div class="card-title"><spring:message code="home.reservation" htmlEscape="true" javaScriptEscape="true"/></div>
          </div>
        </a>


        <!-- Información -->
        <a href="<c:url value ="/user/profile" />">
          <div class="card bg-green-600 text-white p-4 rounded shadow hover:bg-green-700 transition">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none"
                 viewBox="0 0 24 24" stroke-width="1.5" stroke="white">
              <path stroke-linecap="round" stroke-linejoin="round"
                    d="m11.25 11.25.041-.02a.75.75 0 0 1 1.063.852l-.708 2.836a.75.75 0 0 0 1.063.853l.041-.021
              M21 12a9 9 0 1 1-18 0 9 9 0 0 1 18 0Zm-9-3.75h.008v.008H12V8.25Z"/>
            </svg>
            <div class="card-title"><spring:message code="home.information" htmlEscape="true" javaScriptEscape="true"/></div>
          </div>
        </a>


        <!-- Vacaciones -->
        <a href="<c:url value ="/user/request_time_off" />">
          <div class="card bg-yellow-600 text-white p-4 rounded shadow hover:bg-yellow-700 transition">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none"
                 viewBox="0 0 24 24" stroke-width="1.5" stroke="white">
              <path stroke-linecap="round" stroke-linejoin="round"
                    d="M6.75 3v2.25M17.25 3v2.25M3 18.75V7.5a2.25 2.25 0 0 1 2.25-2.25h13.5A2.25 2.25 0 0 1 21 7.5v11.25
              m-18 0A2.25 2.25 0 0 0 5.25 21h13.5A2.25 2.25 0 0 0 21 18.75m-18 0v-7.5A2.25 2.25 0 0 1 5.25 9h13.5
              A2.25 2.25 0 0 1 21 11.25v7.5m-9-6h.008v.008H12v-.008ZM12 15h.008v.008H12V15Zm0 2.25h.008v.008H12v-.008ZM9.75
              15h.008v.008H9.75V15Zm0 2.25h.008v.008H9.75v-.008ZM7.5 15h.008v.008H7.5V15Zm0 2.25h.008v.008H7.5v-.008Zm6.75
              -4.5h.008v.008h-.008v-.008Zm0 2.25h.008v.008h-.008V15Zm0 2.25h.008v.008h-.008v-.008Zm2.25-4.5h.008v.008H16.5v
              -.008Zm0 2.25h.008v.008H16.5V15Z"/>
            </svg>
            <div class="card-title"><spring:message code="home.vacations" htmlEscape="true" javaScriptEscape="true"/></div>
          </div>
        </a>
      </div>
      </div>
    </div>
    <div>
      <img class="circle-logout-btn" src="<c:url value="/resources/images/default_user.png"/>" alt="user photo">
      <button class="circle-logout-btn" onclick="location.href='<c:url value="/logout"/>'">
        <i class="fas fa-sign-out-alt"></i>
      </button>
    </div>
  </div>
</div>
<script>
  window.addEventListener('load', function() {
    const loader = document.getElementById('loader');
    setTimeout(function() {
      loader.classList.add('fade-out');
    }, 2000);
  });
</script>
</body>
</html>
