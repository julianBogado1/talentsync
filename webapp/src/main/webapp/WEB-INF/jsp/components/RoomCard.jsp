<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <title><spring:message code="roomcard.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <style>
        /* Room Card Styles */
        .room-card {
            background-color: var(--color-bg-primary);
            border: 1px solid var(--color-bg-active);
            border-radius: 4px;
            padding: 20px;
            width: 100%;
            transition: all 0.2s ease;
        }

        .room-card:hover {
            border-color: var(--color-border-secondary);
            transform: translateY(-2px);
        }

        .card-header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 12px;
        }

        .room-title {
            font-size: 18px;
            font-weight: 600;
            color: var(--color-text-primary);
            letter-spacing: -0.3px;
        }

        .room-description {
            font-size: 14px;
            font-weight: 400;
            color: var(--color-text-tertiary);
            line-height: 1.5;
        }

        .delete-button {
            background-color: var(--color-bg-primary);;
            color: var(--color-text-primary);
            border: 1px solid var(--color-border-secondary);
            border-radius: 4px;
            width: 36px;
            height: 36px;
            display: flex;
            align-items: center;
            justify-content: center;
            cursor: pointer;
            transition: all 0.2s ease;
            padding: 0;
        }

        .delete-button:hover {
            background-color: var(--color-text-primary);
            color: var(--color-bg-primary);;
        }

        .delete-button:active {
            transform: scale(0.95);
        }

        .delete-icon {
            width: 18px;
            height: 18px;
        }
    </style>
</head>
<body>
<div class="room-card">
    <div class="card-header">
        <h5 class="room-title"><c:out value="${param.name}" escapeXml="true"/></h5>
        <c:url value="/hr/manage_rooms/remove"  var="submitUrl"/>
        <form method="post" action="${submitUrl}">
            <input type="hidden" name="roomId"
                   value="${param.id}"/>
            <button class="delete-button">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="delete-icon">
                    <path stroke-linecap="round" stroke-linejoin="round" d="m14.74 9-.346 9m-4.788 0L9.26 9m9.968-3.21c.342.052.682.107 1.022.166m-1.022-.165L18.16 19.673a2.25 2.25 0 0 1-2.244 2.077H8.084a2.25 2.25 0 0 1-2.244-2.077L4.772 5.79m14.456 0a48.108 48.108 0 0 0-3.478-.397m-12 .562c.34-.059.68-.114 1.022-.165m0 0a48.11 48.11 0 0 1 3.478-.397m7.5 0v-.916c0-1.18-.91-2.164-2.09-2.201a51.964 51.964 0 0 0-3.32 0c-1.18.037-2.09 1.022-2.09 2.201v.916m7.5 0a48.667 48.667 0 0 0-7.5 0" />
                </svg>
            </button>
        </form>
    </div>
    <p class="room-description">
        <spring:message code="manageRooms.roomCard.description" arguments="${param.building},${param.floor}, ${param.capacity}" htmlEscape="true" javaScriptEscape="true"/>
    </p>
</div>
</body>
</html>

