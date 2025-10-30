<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<div>
    <form:form action="${pageContext.request.contextPath}/Exam/add" method="post" modelAttribute="examDto">
        <form:label path="title">Tilte </form:label> <br/>
        <form:input path="title"  name="title"  /> <br />
        <form:errors path="title" cssStyle="color: red" /> <br />

        <form:label path="description">Description </form:label> <br/>
        <form:input path="description"  name="description"  /> <br />
        <form:errors path="description" cssStyle="color: red" /> <br />

        <button type="submit">Lưu</button>
    </form:form>
</div>
</body>
</html>
