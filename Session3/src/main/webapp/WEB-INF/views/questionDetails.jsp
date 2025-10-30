<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Question Detail</title>
</head>
<body>
<h2>Chi tiết câu hỏi</h2>
<h4>${question.content}</h4>

<p>Nội dung: ${question.content}</p>

<h4>Danh sách đáp án</h4>
<c:forEach var="answer" items="${answers}" varStatus="status">
<p>${answer.content}
<strong>
    <c:if test="${answer.isCorrect}">
        (Đáp án đúng)
    </c:if>
</strong>
</p>
</c:forEach>
<div>
    <a href="<%=request.getContextPath()%>/Answer/initAdd?questionId=${question.id}">Thêm đáp án</a>
</div>
</body>
</html>
