<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 01.06.2026
  Time: 14:24
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<h2>Orders</h2>

<c:forEach var="o" items="${orders}">
    <div>${o.product}</div>
</c:forEach>
<h3>Add Order</h3>
<form method="post" action="profile">
    <input name="product" placeholder="Product"/>
    <button type="submit">Add</button>
</form>
<form method="post" action="logout">
    <button type="submit">Logout</button>
</form>