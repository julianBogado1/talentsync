<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<html>
<head>
    <link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/base/base.css"/>"/>
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body>
    <h1><spring:message code="img.up" htmlEscape="true" javaScriptEscape="true"/></h1>
    <form action="${pageContext.request.contextPath}/private/upload_image" method="post" enctype="multipart/form-data" name>
        <input name="image" type="file" accept=".png, .jpg, .jpeg"/>
        <button type="submit">Upload</button>
    </form>
</body>
</html>