<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<html>
<head>
    <title><spring:message code="roomcard.title" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/searchUserCard.css"/>"/>
</head>
<body>
<div class="user-profile-card">
    <div class="user-profile-card-content">
        <div class="user-avatar-section">
            <img src="<c:url value='/images/${param.photo}'/>" class="user-profile-avatar">
            <div class="user-status-indicator ${param.user_state == 0 ? 'active' : 'inactive'}"></div>
        </div>

        <!-- User Information Section -->
        <div class="user-info-section">
            <h3 class="user-profile-name"><c:out value="${param.username}" escapeXml="true"/></h3>
            <p class="user-profile-role"><c:out value="${param.job_title}" escapeXml="true"/></p>
            <c:choose>
                <c:when test="${not empty param.bio}">
                    <p class="user-profile-bio"><c:out value="${param.bio}" escapeXml="true"/></p>
                </c:when>
                <c:otherwise>
                    <p class="user-profile-bio user-bio-empty">
                        <spring:message code="userProfileCard.noBio" htmlEscape="true" javaScriptEscape="true"/>
                    </p>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- Email Action Section -->
        <div class="email-action-section">
            <button class="email-action-btn" onclick="copyEmailToClipboard('${param.user_email}', this)" title="<spring:message code='userProfileCard.copyEmail' htmlEscape='true' javaScriptEscape='true'/> - ${param.user_email}">
                <svg xmlns="http://www.w3.org/2000/svg" class="email-icon" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <rect width="20" height="16" x="2" y="4" rx="2" />
                    <path d="m22 7-8.97 5.7a1.94 1.94 0 0 1-2.06 0L2 7" />
                </svg>
            </button>
        </div>
    </div>

    <!-- Success notification for copy action -->
    <div class="copy-notification" id="copyNotification-${param.user_id}">
        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M20 6 9 17l-5-5" />
        </svg>
        <span><spring:message code="userProfileCard.emailCopied" htmlEscape="true" javaScriptEscape="true"/></span>
    </div>
</div>

<script>
    function copyEmailToClipboard(email, button) {
        // Get the user ID from the button's parent card
        const card = button.closest('.user-profile-card');
        const notification = card.querySelector('.copy-notification');

        // Create a temporary textarea element
        const tempTextarea = document.createElement('textarea');
        tempTextarea.value = email;
        document.body.appendChild(tempTextarea);

        // Select and copy the text
        tempTextarea.select();
        tempTextarea.setSelectionRange(0, 99999); // For mobile devices

        try {
            const successful = document.execCommand('copy');
            if (successful) {
                showCopyNotification(notification);
                animateButton(button);
            } else {
                // Fallback for modern browsers
                navigator.clipboard.writeText(email).then(function() {
                    showCopyNotification(notification);
                    animateButton(button);
                }).catch(function(err) {
                    console.error('Failed to copy email: ', err);
                    alert('Failed to copy email to clipboard');
                });
            }
        } catch (err) {
            // Modern clipboard API fallback
            if (navigator.clipboard) {
                navigator.clipboard.writeText(email).then(function() {
                    showCopyNotification(notification);
                    animateButton(button);
                }).catch(function(err) {
                    console.error('Failed to copy email: ', err);
                    alert('Failed to copy email to clipboard');
                });
            } else {
                alert('Copy to clipboard not supported in this browser');
            }
        }

        // Remove the temporary element
        document.body.removeChild(tempTextarea);
    }

    function showCopyNotification(notification) {
        notification.classList.add('show');

        setTimeout(function() {
            notification.classList.remove('show');
        }, 2000);
    }

    function animateButton(button) {
        button.classList.add('copied');

        setTimeout(function() {
            button.classList.remove('copied');
        }, 1000);
    }
</script>
</body>
</html>