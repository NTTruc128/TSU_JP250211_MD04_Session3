<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh sách câu hỏi</title>
</head>
<body>
<h3>Danh sách câu hỏi</h3>
<h4>Bài thi: ${exam.title}</h4>
<div>
  <a href="<%=request.getContextPath()%>/Question/initAdd?id=${exam.id}">Thêm mới câu hỏi</a>
</div>

<table border="1">
  <thead>
  <tr>
    <th>ID</th>
    <th>Nội dung</th>
    <th>Hành động</th>
  </tr>
  </thead>

  <tbody>
  <c:forEach items="${questions}" var="question" varStatus="status">
    <tr>
      <td>${status.index + 1}</td>
      <td>${question.content}</td>
      <td>
        <a href="<%=request.getContextPath()%>/Answer/findAll?questionId=${question.id}">Xem chi tiết</a>
      </td>
    </tr>
  </c:forEach>
  </tbody>
</table>
</body>
</html>
