<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="<c:url value="/resources/css/modules/dropDown.css"/>"/>
</head>
<body>
<form:label path="roomId">
    <spring:message code="event.room" htmlEscape="true" javaScriptEscape="true"/>

    <form:hidden path="roomId" id="roomIdInput"/>

    <div id="roomsDropdown" class="dropdown-container">
        <button type="button" class="dropdown-button form-input">
            <span class="dropdown-button-text">
                <c:set var="selectedRoomText"><spring:message code="event.room" htmlEscape="true" javaScriptEscape="true" text="Select a room"/></c:set>
                <c:forEach items="${rooms}" var="room">
                    <c:if test="${room.id == eventForm.roomId}">
                        <c:set var="selectedRoomText" value="${room.name}" />
                    </c:if>
                </c:forEach>
                <c:out value="${selectedRoomText}"/>
            </span>
            <span class="dropdown-icon"><c:out value="▼" escapeXml="true"/></span>
        </button>

        <div class="dropdown-menu">
            <c:if test="${empty rooms}">
                <div class="dropdown-empty"><spring:message code="no.rooms.available" htmlEscape="true" javaScriptEscape="true"/></div>
            </c:if>

            <c:if test="${not empty rooms}">
                <c:set var="currentBuilding" value="" />

                <c:forEach items="${rooms}" var="room">
                    <c:if test="${currentBuilding ne room.building}">
                        <c:set var="currentBuilding" value="${room.building}" />
                        <div class="dropdown-building"><c:out value="${room.building}"/></div>
                    </c:if>

                    <div class="dropdown-item ${room.id == eventForm.roomId ? 'selected' : ''}"
                         data-room-id="<c:out value='${room.id}' escapeXml="true"/>"
                         data-building="<c:out value='${room.building}' escapeXml="true"/>"
                         data-floor="<c:out value='${room.floor}' escapeXml="true"/>"
                         data-name="<c:out value='${room.name}' escapeXml="true"/>">
                        <div class="dropdown-item-room"><c:out value="${room.name}" escapeXml="true"/></div>
                        <div class="dropdown-floor"><spring:message code="room.dropdown" arguments="${room.floor}" javaScriptEscape="true" htmlEscape="true"/></div>


                    </div>
                </c:forEach>
            </c:if>
        </div>
    </div>

</form:label>
<form:errors path="roomId" cssClass="error" element="p"/>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        const dropdownContainer = document.getElementById('roomsDropdown');
        const dropdownButton = dropdownContainer.querySelector('.dropdown-button');
        const dropdownButtonText = dropdownButton.querySelector('.dropdown-button-text');
        const dropdownIcon = dropdownButton.querySelector('.dropdown-icon');
        const dropdownMenu = dropdownContainer.querySelector('.dropdown-menu');
        const roomItems = dropdownMenu.querySelectorAll('.dropdown-item');
        const roomIdInput = document.getElementById('roomIdInput');

        let isOpen = false;

        // Toggle dropdown on button click
        dropdownButton.addEventListener('click', function(e) {
            e.preventDefault(); // Prevent form submission
            toggleDropdown();
        });

        // Close dropdown when clicking outside
        document.addEventListener('click', function(e) {
            if (!dropdownContainer.contains(e.target)) {
                closeDropdown();
            }
        });

        // Handle room selection
        roomItems.forEach(item => {
            item.addEventListener('click', function() {
                const roomId = this.dataset.roomId;
                const roomName = this.dataset.name;

                selectRoom(roomId, roomName, this);
            });
        });

        // Handle keyboard navigation
        dropdownMenu.addEventListener('keydown', function(e) {
            if (e.key === 'Escape') {
                closeDropdown();
            }
        });

        function toggleDropdown() {
            if (isOpen) {
                closeDropdown();
            } else {
                openDropdown();
            }
        }

        function openDropdown() {
            isOpen = true;
            dropdownMenu.classList.add('open');
            dropdownIcon.classList.add('open');
        }

        function closeDropdown() {
            isOpen = false;
            dropdownMenu.classList.remove('open');
            dropdownIcon.classList.remove('open');
        }

        function selectRoom(roomId, roomName, element) {
            // Update the hidden input with the selected room ID
            roomIdInput.value = roomId;

            // Update button text - ONLY show the room name
            dropdownButtonText.textContent = roomName;

            // Update selected item styling
            roomItems.forEach(item => {
                item.classList.remove('selected');
            });
            element.classList.add('selected');

            // Close dropdown
            closeDropdown();

            // Trigger change event on the hidden input
            const event = new Event('change', { bubbles: true });
            roomIdInput.dispatchEvent(event);
        }

        // Initialize the dropdown if a room is already selected
        if (roomIdInput.value) {
            const selectedItem = dropdownMenu.querySelector(`.dropdown-item[data-room-id="${roomIdInput.value}"]`);
            if (selectedItem) {
                const roomName = selectedItem.dataset.name;

                // Just update the text, don't trigger the full selection
                dropdownButtonText.textContent = roomName;
                selectedItem.classList.add('selected');
            }
        }
    });
</script>
</body>