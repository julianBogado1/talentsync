<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="reservation.title" htmlEscape="true"/> </title>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/addAmenityButtton.css"/>"/>
</head>
<div class="add-amenity-container">
    <!-- Add button -->
    <button id="add-amenity-button" class="add-button" aria-label="Add new amenity">
        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" d="M12 4.5v15m7.5-7.5h-15" />
        </svg>
    </button>

    <div id="modal-overlay" class="modal-overlay"></div>

    <div id="add-amenity-modal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h3><spring:message code="amenities.addNew" htmlEscape="true" /></h3>
                <button id="close-modal" class="close-button">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M6 18L18 6M6 6l12 12" />
                    </svg>
                </button>
            </div>

            <form:form id="amenityForm" modelAttribute="amenityForm" action="${pageContext.request.contextPath}/hr/amenities/add" method="post">
                <div class="form-group">
                    <form:label path="name">
                        <spring:message code="amenities.name" htmlEscape="true" />
                    </form:label>
                    <form:input path="name" cssClass="form-input" required="true" />
                    <form:errors path="name" cssClass="error" />
                </div>
                <form:hidden path="enterpriseId" value="${enterpriseId}" />

                <div class="form-actions">
                    <button type="submit" class="btn-primary">
                        <spring:message code="amenities.add" htmlEscape="true" />
                    </button>
                    <button type="button" class="btn-cancel" id="cancel-add">
                        <spring:message code="amenities.cancel" htmlEscape="true" />
                    </button>
                </div>
            </form:form>
        </div>
    </div>
</div>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        const addButton = document.getElementById('add-amenity-button');
        const modal = document.getElementById('add-amenity-modal');
        const overlay = document.getElementById('modal-overlay');
        const closeButton = document.getElementById('close-modal');
        const cancelButton = document.getElementById('cancel-add');

        // Open modal
        addButton.addEventListener('click', function() {
            modal.classList.add('open');
            overlay.classList.add('open');
        });

        // Close modal functions
        function closeModal() {
            modal.classList.remove('open');
            overlay.classList.remove('open');
        }

        closeButton.addEventListener('click', closeModal);
        cancelButton.addEventListener('click', closeModal);
        overlay.addEventListener('click', closeModal);

        // Prevent closing when clicking inside the modal
        modal.addEventListener('click', function(event) {
            event.stopPropagation();
        });

        // Handle form submission
        document.getElementById('amenityForm').addEventListener('submit', function(event) {
            // You can add validation here if needed
            // If using AJAX submission, prevent default and handle submission manually
            // event.preventDefault();

            // For normal form submission, the form will submit naturally
        });
    });
</script>