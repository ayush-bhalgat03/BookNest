<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Checkout - BookNest</title>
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
  <h2>Checkout</h2>

  <form action="${pageContext.request.contextPath}/checkout" method="post">
    <div class="mb-3">
      <label for="name" class="form-label">Full Name</label>
      <input type="text" class="form-control" id="name" name="name" required />
    </div>
    <div class="mb-3">
      <label for="address" class="form-label">Shipping Address</label>
      <textarea class="form-control" id="address" name="address" rows="3" required></textarea>
    </div>
    <div class="mb-3">
      <label for="paymentMode" class="form-label">Payment Mode</label>
      <select class="form-select" id="paymentMode" name="paymentMode" required>
        <option value="">Select a payment method</option>
        <option value="Credit Card">Credit Card</option>
        <option value="Debit Card">Debit Card</option>
        <option value="Net Banking">Net Banking</option>
        <option value="Cash on Delivery">Cash on Delivery</option>
      </select>
    </div>
    <button type="submit" class="btn btn-primary">Place Order</button>
  </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
