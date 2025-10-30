<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Answer</title>
</head>
<body>
<div>
    <h3>Thêm đáp án</h3>
    <form:form action="${pageContext.request.contextPath}/Answer/add" method="post" modelAttribute="answerDto">

        <input type="hidden" name="questionId" value="${question.id}" >
        <form:label path="content">Nội dung</form:label> <br />
        <form:input path="content" /> <br />


        <form:label path="isCorrect">Đáp án đúng? </form:label> <br />
        <form:select path="isCorrect" >
            <form:option value="true" label="Đúng" />
            <form:option value="false" label="Sai" />
        </form:select> <br />

        <button type="submit">Thêm</button>
    </form:form>
</div>
</body>
</html>
