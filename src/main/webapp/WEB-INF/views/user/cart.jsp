<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Your Cart - BookNest</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">BookNest</a>
    <div>
      <a href="${pageContext.request.contextPath}/dashboard" class="text-white me-3">Dashboard</a>
      <a href="${pageContext.request.contextPath}/profile" class="text-white me-3">Profile</a>
      <a href="${pageContext.request.contextPath}/logout" class="text-white">Logout</a>
    </div>
  </div>
</nav>

<div class="container mt-4">
  <h2>Your Cart</h2>

  <c:if test="${empty cartItems}">
    <div class="alert alert-info">Your cart is empty.</div>
  </c:if>

  <c:if test="${not empty cartItems}">
    <c:set var="totalPrice" value="0" scope="page" />
    <table class="table table-striped">
      <thead>
      <tr>
        <th>Title</th>
        <th>Author</th>
        <th>Price (₹)</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="item" items="${cartItems}">
        <tr>
          <td>${item.title}</td>
          <td>${item.author}</td>
          <td>${item.price}</td>
        </tr>
        <c:set var="totalPrice" value="${totalPrice + item.price}" />
      </c:forEach>
      </tbody>
      <tfoot>
      <tr>
        <th colspan="2" class="text-end">Total:</th>
        <th>₹${totalPrice}</th>
      </tr>
      </tfoot>
    </table>

    <form action="${pageContext.request.contextPath}/checkout" method="post">
      <button type="submit" class="btn btn-success">Proceed to Checkout</button>
    </form>
  </c:if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
