<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Document</title>
  </head>
  <body>
  <form action="" method="post">
    <h3>Câu hỏi: ${question.content}</h3>
    <c:forEach var="answer" items="${answers}">
      <label for="${answer.id}">
        <input type="radio" value="${answer.correct}" name="answer" id="${answer.id}">
        ${answer.content}
      </label>
    </c:forEach>
    <button type="submit">Submit</button>
  </form>

  <c:if test="${not empty message}">
    <div>
      <script>
        alert("${message}")
      </script>
    </div>
  </c:if>
  </body>
</html>
