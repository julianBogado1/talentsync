<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/info.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/modals/info.css"/>"/>
    <script src="<c:url value="/resources/js/modals/info.js"/>"></script>
</head>
<body>
    <div class="card info-card">
        <div class="card-header">
            <h2 class="card-title"><spring:message code="dashboard.info.needhelp" htmlEscape="true"/></h2>
        </div>
        <div class="info-icon">
            <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                <circle cx="12" cy="12" r="10"></circle>
                <path d="M9.09 9a3 3 0 0 1 5.83 1c0 2-3 3-3 3"></path>
                <line x1="12" y1="17" x2="12.01" y2="17"></line>
            </svg>
        </div>
        <div class ="info-subtitle">
        <p><spring:message code="dashboard.info.subtitle" htmlEscape="true"/></p>
        </div>
        <button class="info-button" id="open-info-modal"><spring:message code="dashboard.info.informationbutton" htmlEscape="true"/></button>
    </div>

    <div id="info-modal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h2><spring:message code="dashboard.info.header" arguments='${enterprise.name}' htmlEscape="true"/></h2>
                <span class="close-info-modal" onclick="closeInfoModal()">&times;</span>
            </div>

            <div class="modal-body">
                <div class="info-section">
                    <div class="info-grid">
                        <div class="info-item">
                            <h4><spring:message code="enterprise.edit.values" htmlEscape="true"/></h4>
                            <p><c:out value="${enterprise.values}" escapeXml="true"/></p>
                        </div>

                        <div class="info-item">
                            <h4><spring:message code="enterprise.edit.mission" htmlEscape="true"/></h4>
                            <p><c:out value="${enterprise.mission}" escapeXml="true"/></p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
