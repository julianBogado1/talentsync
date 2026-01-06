<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>


<html>
<head>
    <title><spring:message code="header.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/components/sideBar.css"/>">
    <script src="<c:url value="/resources/js/components/sideBar.js"/>"></script>
</head>
<body>
<div class="sidebar">
    <div class="sidebar-header">
        <div class="logo-container">
            <img src="<c:url value='/resources/images/logo.png' />" alt="Logo" />
            <a class="logo-text" href="<c:url value="/user"/>"><spring:message code="header.brand" htmlEscape="true" javaScriptEscape="true"/></a>
        </div>
    </div>

    <div class="sidebar-content" id="dashboard-section">
        <div class="sidebar-section">
            <h3 class="section-title"><spring:message code="header.dashboard" htmlEscape="true" javaScriptEscape="true"/></h3>
            <div class="nav-links">
                <a class="nav-link" href="<c:url value="/user"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M3.75 6A2.25 2.25 0 0 1 6 3.75h2.25A2.25 2.25 0 0 1 10.5 6v2.25a2.25 2.25 0 0 1-2.25 2.25H6a2.25 2.25 0 0 1-2.25-2.25V6ZM3.75 15.75A2.25 2.25 0 0 1 6 13.5h2.25a2.25 2.25 0 0 1 2.25 2.25V18a2.25 2.25 0 0 1-2.25 2.25H6A2.25 2.25 0 0 1 3.75 18v-2.25ZM13.5 6a2.25 2.25 0 0 1 2.25-2.25H18A2.25 2.25 0 0 1 20.25 6v2.25A2.25 2.25 0 0 1 18 10.5h-2.25a2.25 2.25 0 0 1-2.25-2.25V6ZM13.5 15.75a2.25 2.25 0 0 1 2.25-2.25H18a2.25 2.25 0 0 1 2.25 2.25V18A2.25 2.25 0 0 1 18 20.25h-2.25A2.25 2.25 0 0 1 13.5 18v-2.25Z" />
                        </svg>
                        <spring:message code="header.dashboard" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
            </div>
        </div>

        <div class="separator"></div>

        <div class="sidebar-section" id="activity-section">
            <h3 class="section-title"><spring:message code="header.activity" htmlEscape="true" javaScriptEscape="true"/></h3>
            <div class="nav-links">
                <a class="nav-link" href="<c:url value="/user/search/"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="m21 21-5.197-5.197m0 0A7.5 7.5 0 1 0 5.196 5.196a7.5 7.5 0 0 0 10.607 10.607Z" />
                        </svg>
                        <spring:message code="search.title" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value="/user/rooms/makereservation"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M6.75 3v2.25M17.25 3v2.25M3 18.75V7.5a2.25 2.25 0 0 1 2.25-2.25h13.5A2.25 2.25 0 0 1 21 7.5v11.25m-18 0A2.25 2.25 0 0 0 5.25 21h13.5A2.25 2.25 0 0 0 21 18.75m-18 0v-7.5A2.25 2.25 0 0 1 5.25 9h13.5A2.25 2.25 0 0 1 21 11.25v7.5" />
                        </svg>
                        <spring:message code="header.reservation" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value='/user/request_time_off'/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M20.25 14.15v4.25c0 1.094-.787 2.036-1.872 2.18-2.087.277-4.216.42-6.378.42s-4.291-.143-6.378-.42c-1.085-.144-1.872-1.086-1.872-2.18v-4.25m16.5 0a2.18 2.18 0 0 0 .75-1.661V8.706c0-1.081-.768-2.015-1.837-2.175a48.114 48.114 0 0 0-3.413-.387m4.5 8.006c-.194.165-.42.295-.673.38A23.978 23.978 0 0 1 12 15.75c-2.648 0-5.195-.429-7.577-1.22a2.016 2.016 0 0 1-.673-.38m0 0A2.18 2.18 0 0 1 3 12.489V8.706c0-1.081.768-2.015 1.837-2.175a48.111 48.111 0 0 1 3.413-.387m7.5 0V5.25A2.25 2.25 0 0 0 13.5 3h-3a2.25 2.25 0 0 0-2.25 2.25v.894m7.5 0a48.667 48.667 0 0 0-7.5 0M12 12.75h.008v.008H12v-.008Z" />
                        </svg>
                        <spring:message code="header.vacations" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value='/events'/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M6.75 3v2.25M17.25 3v2.25M3 18.75V7.5a2.25 2.25 0 0 1 2.25-2.25h13.5A2.25 2.25 0 0 1 21 7.5v11.25m-18 0A2.25 2.25 0 0 0 5.25 21h13.5A2.25 2.25 0 0 0 21 18.75m-18 0v-7.5A2.25 2.25 0 0 1 5.25 9h13.5A2.25 2.25 0 0 1 21 11.25v7.5m-9-6h.008v.008H12v-.008ZM12 15h.008v.008H12V15Zm0 2.25h.008v.008H12v-.008ZM9.75 15h.008v.008H9.75V15Zm0 2.25h.008v.008H9.75v-.008ZM7.5 15h.008v.008H7.5V15Zm0 2.25h.008v.008H7.5v-.008Zm6.75-4.5h.008v.008h-.008v-.008Zm0 2.25h.008v.008h-.008V15Zm0 2.25h.008v.008h-.008v-.008Zm2.25-4.5h.008v.008H16.5v-.008Zm0 2.25h.008v.008H16.5V15Z" />
                        </svg>
                        <spring:message code="header.events" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
            </div>
        </div>

        <div class="separator"></div>
        <c:if test="${user.role != 2}">
        <div class="sidebar-section" id="hr-section">
            <h3 class="section-title"><spring:message code="header.rrhhpanel" htmlEscape="true" javaScriptEscape="true"/></h3>
            <div class="nav-links">
                <a class="nav-link" href="<c:url value="/hr/manage_rooms"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M2.25 21h19.5m-18-18v18m10.5-18v18m6-13.5V21M6.75 6.75h.75m-.75 3h.75m-.75 3h.75m3-6h.75m-.75 3h.75m-.75 3h.75M6.75 21v-3.375c0-.621.504-1.125 1.125-1.125h2.25c.621 0 1.125.504 1.125 1.125V21M3 3h12m-.75 4.5H21m-3.75 3.75h.008v.008h-.008v-.008Zm0 3h.008v.008h-.008v-.008Zm0 3h.008v.008h-.008v-.008Z" />
                        </svg>
                        <spring:message code="header.rooms" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value="/hr/manage_vacations"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M17.982 18.725A7.488 7.488 0 0 0 12 15.75a7.488 7.488 0 0 0-5.982 2.975m11.963 0a9 9 0 1 0-11.963 0m11.963 0A8.966 8.966 0 0 1 12 21a8.966 8.966 0 0 1-5.982-2.275M15 9.75a3 3 0 1 1-6 0 3 3 0 0 1 6 0Z" />
                        </svg>
                        <spring:message code="header.manage-vacations" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>

                <a class="nav-link" href="<c:url value="/hr/create_user"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M17.982 18.725A7.488 7.488 0 0 0 12 15.75a7.488 7.488 0 0 0-5.982 2.975m11.963 0a9 9 0 1 0-11.963 0m11.963 0A8.966 8.966 0 0 1 12 21a8.966 8.966 0 0 1-5.982-2.275M15 9.75a3 3 0 1 1-6 0 3 3 0 0 1 6 0Z" />
                        </svg>
                        <spring:message code="header.create-user" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value="/hr/create-event"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M15.666 3.888A2.25 2.25 0 0 0 13.5 2.25h-3c-1.03 0-1.9.693-2.166 1.638m7.332 0c.055.194.084.4.084.612v0a.75.75 0 0 1-.75.75H9a.75.75 0 0 1-.75-.75v0c0-.212.03-.418.084-.612m7.332 0c.646.049 1.288.11 1.927.184 1.1.128 1.907 1.077 1.907 2.185V19.5a2.25 2.25 0 0 1-2.25 2.25H6.75A2.25 2.25 0 0 1 4.5 19.5V6.257c0-1.108.806-2.057 1.907-2.185a48.208 48.208 0 0 1 1.927-.184" />
                        </svg>
                        <spring:message code="header.events.create" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value="/hr/create-announcement"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M3 10.5V6.75A1.5 1.5 0 0 1 4.5 5.25H7.5l9-3v18l-9-3H4.5a1.5 1.5 0 0 1-1.5-1.5v-3.75M7.5 14.25v3.75m12-7.5h1.5M19.5 6h1.5" />
                        </svg>
                        <spring:message code="announcement.create" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value="/hr/selfevaluations"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M3.75 3v11.25A2.25 2.25 0 0 0 6 16.5h2.25M3.75 3h-1.5m1.5 0h16.5m0 0h1.5m-1.5 0v11.25A2.25 2.25 0 0 1 18 16.5h-2.25m-7.5 0h7.5m-7.5 0-1 3m8.5-3 1 3m0 0 .5 1.5m-.5-1.5h-9.5m0 0-.5 1.5m.75-9 3-3 2.148 2.148A12.061 12.061 0 0 1 16.5 7.605" />
                        </svg>
                        <spring:message code="header.manage.selfeval" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
            </div>
        </div>

        <div class="separator"></div>
        </c:if>
        <c:if test="${user.role == 3 || user.role == 0}">
        <div class="sidebar-section" id="enterprise-section">
            <h3 class="section-title"><spring:message code="header.enterprisePanel" htmlEscape="true" javaScriptEscape="true"/></h3>
            <div class="nav-links">
                <a class="nav-link" href="<c:url value="/enterprise/dashboard"/>">
                    <div class="link-content">
                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                            <path stroke-linecap="round" stroke-linejoin="round" d="M2.25 21h19.5m-18-18v18m10.5-18v18m6-13.5V21M6.75 6.75h.75m-.75 3h.75m-.75 3h.75m3-6h.75m-.75 3h.75m-.75 3h.75M6.75 21v-3.375c0-.621.504-1.125 1.125-1.125h2.25c.621 0 1.125.504 1.125 1.125V21M3 3h12m-.75 4.5H21m-3.75 3.75h.008v.008h-.008v-.008Zm0 3h.008v.008h-.008v-.008Zm0 3h.008v.008h-.008v-.008Z" />
                        </svg>
                        <spring:message code="header.dashboard" htmlEscape="true" javaScriptEscape="true"/>
                    </div>
                    <span class="arrow">›</span>
                </a>
            </div>
        </div>
        <div class="separator"></div>
        </c:if>
        <div class="sidebar-section" id="profile-section">
            <h3 class="section-title"><spring:message code="profile.title" htmlEscape="true" javaScriptEscape="true"/></h3>
            <div class="nav-links">
                <a class="nav-link" href="<c:url value='/user/profile'/>">
                <div class="link-content">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M17.982 18.725A7.488 7.488 0 0 0 12 15.75a7.488 7.488 0 0 0-5.982 2.975m11.963 0a9 9 0 1 0-11.963 0m11.963 0A8.966 8.966 0 0 1 12 21a8.966 8.966 0 0 1-5.982-2.275M15 9.75a3 3 0 1 1-6 0 3 3 0 0 1 6 0Z" />
                    </svg>
                    <spring:message code="header.profile" htmlEscape="true" javaScriptEscape="true"/>
                </div>
                <span class="arrow">›</span>
                </a>
                <a class="nav-link" href="<c:url value='/logout'/>">
                <div class="link-content">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="link-icon">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M15.75 9V5.25A2.25 2.25 0 0013.5 3h-6A2.25 2.25 0 005.25 5.25v13.5A2.25 2.25 0 007.5 21h6a2.25 2.25 0 002.25-2.25V15m3-3H9m6-3l3 3-3 3" />
                    </svg>
                    <spring:message code="logout" htmlEscape="true" javaScriptEscape="true"/>
                </div>
                <span class="arrow">›</span>
                </a>
            </div>
        </div>
    </div>
</div>
</body>
</html>