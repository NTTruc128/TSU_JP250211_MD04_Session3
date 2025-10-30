<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>
      Add Question
    </title>
</head>
<body>
<h3>Thêm mới câu hỏi</h3>
<form:form method="post" action="${pageContext.request.contextPath}/Question/addQuestion?id=${exam.id}" modelAttribute="questionDto">
  <form:label path="content">Nội dung</form:label> <br />
  <form:input path="content" /> <br />
    <form:errors path="content" cssStyle="color: red" /> <br />

    <button type="submit">Thêm</button>
</form:form>
</body>
</html>
