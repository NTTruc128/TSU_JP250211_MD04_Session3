<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Exam List</title>
</head>
<body>
<h3>Danh sách bài thi</h3>
<div>
<a href="<%=request.getContextPath()%>/Exam/initAdd">Thêm mới bài thi</a>
</div>
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tiêu đề</th>
        <th>Mô tả</th>
        <th>Hành động</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach items="${exams}" var="exam">
    <tr>
        <td>${exam.id}</td>
        <td>${exam.title}</td>
        <td>${exam.description}</td>
        <td>
            <a href="<%=request.getContextPath()%>/Question/findAll?id=${exam.id}">Xem chi tiết</a>
        </td>
    </tr>
    </c:forEach>
    </tbody>
</table>


<div>
    <c:forEach var="i" items="${pages}">
        <a href="<%=request.getContextPath()%>/Exam/findAll?page=${i}&size=${size}&search=${search}">${i + 1}</a>
    </c:forEach>
</div>
</body>
</html>
