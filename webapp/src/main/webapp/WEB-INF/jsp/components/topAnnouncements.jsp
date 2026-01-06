<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/announcements.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modals/announcementModal.css"/>"/>
    <script src="<c:url value="/resources/js/modals/announcementModal.js"/>"></script>
</head>
<body>
<div class="card announcements-card">
    <div class="card-header">
        <h2 class="card-title"><spring:message code="topa.title" htmlEscape="true" javaScriptEscape="true"/></h2>
    </div>
    <div class="announcement-list">
        <c:if test="${announcementsSize>0}">
            <c:forEach var="announcement" items="${announcements}">
                <div class="announcement-item"
                     id="announcement-<c:out value='${announcement.id}' escapeXml='true'/>"
                     data-title="<c:out value='${announcement.title}' escapeXml='true'/>"
                     data-date="<c:out value='${announcement.getFormattedDate()}' escapeXml='true'/>"
                     data-description="<c:out value='${announcement.description}' escapeXml='true'/>"
                     <c:if test="${announcement.banner != null}">data-image="<c:url value='/images/${announcement.banner.id}'/>"</c:if>>
                    <div class="announcement-title">
                        <span><c:out value="${announcement.title}" escapeXml="true"/></span>
                        <span class="announcement-date"><c:out value="${announcement.getFormattedDate()}" escapeXml="true"/></span>
                    </div>
                    <div class="announcement-content">
                        <c:out value="${fn:substring(announcement.description, 0, 100)}" escapeXml="true"/>
                    </div>
                </div>
            </c:forEach>
        </c:if>
        <c:if test="${announcementsSize<=0}">
            <div class="empty-state">
                <spring:message code="announcement.dashboard.empty" htmlEscape="true" javaScriptEscape="true"/>
            </div>
        </c:if>
    </div>
</div>

<div id="announcement-modal" class="modal">
    <div class="modal-content">
        <div class="modal-header">
            <h2 id="announcement-modal-title"></h2>
            <span class="close-announcement-modal" onclick="closeAnnouncementModal()">&times;</span>
        </div>

        <div class="modal-body">
            <div class="announcement-modal-date" id="announcement-modal-date"></div>
            <div class="announcement-modal-description" id="announcement-modal-description"></div>
            <div class="announcement-modal-image-container" id="announcement-modal-image-container">
                <img id="announcement-modal-image" alt="Announcement banner" />
            </div>
        </div>
    </div>
</div>
</body>
</html>