<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 01.06.2026
  Time: 14:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Login</title>
</head>
<body>

<h2>Login</h2>

<form method="post"
      action="login">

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

    <button type="submit">
        Sign in
    </button>

</form>

<br>

<a href="register">
    Registration
</a>

</body>
</html>
