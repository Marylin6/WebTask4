<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 01.06.2026
  Time: 14:24
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Orders</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">
</head>
<body>

<h2>Orders</h2>

<form method="post"
      action="order/add">

    Product:
    <input type="text"
           name="productName"
           required>

    <button type="submit">
        Add
    </button>

</form>

<hr>

<table>
    <tr>
        <th>№</th>
        <th>Product</th>
        <th>Action</th>
    </tr>

    <c:forEach var="order"
               items="${orders}"
               varStatus="status">

        <tr>
            <td>
                    ${status.count}
            </td>

            <td>
                    ${order.productName}
            </td>

            <td>
                <form method="post"
                      action="${pageContext.request.contextPath}/order/delete">

                    <input type="hidden"
                           name="id"
                           value="${order.id}">

                    <button type="submit">
                        Delete
                    </button>

                </form>
            </td>

        </tr>

    </c:forEach>

</table>

<br>

<a href="logout">
    Logout
</a>

</body>
</html>