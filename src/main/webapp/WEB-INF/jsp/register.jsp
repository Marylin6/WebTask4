<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 01.06.2026
  Time: 14:22
  To change this template use File | Settings | File Templates.
--%>


<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:if test="${not empty error}">
    <div class="error">
            ${error}
    </div>
</c:if>

<html>
<head>
    <title>Register</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">
</head>
<body>

<h2>Registration</h2>

<form method="post" action="register">

    Login:
    <input type="text"
           name="login"
           required>

    <br><br>

    Password:
    <input type="password"
           name="password"
           required>

    <br><br>

    <button type="submit">Register</button>

</form>

<br>

<a href="login">Login</a>

</body>
</html>