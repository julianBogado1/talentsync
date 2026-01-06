<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<head>
    <meta charset="UTF-8">
    <title><spring:message code="reservation.title" htmlEscape="true"/> </title>
    <script src="<c:url value="/resources/js/components/amenityMultiSelector.js"/>"></script>
    <link rel="stylesheet" href="<c:url value="/resources/css/components/amenityMultiSelector.css"/>"/>
</head>
<body>
<div class="amenities-select-container">
    <button  type="button" id="amenities-dropdown" class="dropdown-trigger" aria-haspopup="true" aria-expanded="false">
    <span>
      <spring:message code="amenities.select" htmlEscape="true" />
    </span>
        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" d="M19.5 8.25l-7.5 7.5-7.5-7.5" />
        </svg>
    </button>

    <div class="dropdown-menu" id="dropdown-menu">
        <!-- Dropdown options from the passed list -->
        <c:forEach items="${amenities}" var="amenity">
            <div class="dropdown-item">
                <input type="checkbox" id="amenity-${amenity.id}" value="${amenity.id}" name="selectedAmenities" class="amenity-checkbox"
                       <c:if test="${selectedAmenities.contains(amenity.id)}">checked</c:if>>
                <label for="amenity-${amenity.id}">${amenity.name}</label>
            </div>
        </c:forEach>
    </div>

    <!-- Selected items will appear here -->
    <div style="clear: both;"></div>

</div>
</body>
