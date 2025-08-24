<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>BookNest - User Dashboard</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    .book-item { padding: 15px; border-bottom: 1px solid #eee; }
  </style>
</head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container">
    <span class="navbar-brand">BookNest</span>
    <div>
      <a href="${pageContext.request.contextPath}/cart" class="text-white me-3">Cart</a>
      <a href="${pageContext.request.contextPath}/profile" class="text-white me-3">Profile</a>
      <a href="${pageContext.request.contextPath}/logout" class="text-white">Logout</a>
    </div>
  </div>
</nav>

<div class="container mt-4">
  <h2 class="mb-4">Available Books</h2>

  <c:if test="${not empty message}">
    <div class="alert alert-success">${message}</div>
  </c:if>

  <c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
  </c:if>

  <div class="list-group">
    <c:forEach items="${books}" var="book">
      <div class="list-group-item book-item">
        <div class="d-flex justify-content-between align-items-center">
          <div>
            <h5>${book.title}</h5>
            <p class="mb-1">by ${book.author} - ₹${book.price}</p>
            <small class="text-muted">${book.description}</small>
          </div>
          <button class="btn btn-primary btn-sm" onclick="addToCart(${book.bookId})">Add to Cart</button>
        </div>
      </div>
    </c:forEach>
  </div>
</div>

<script>
  function addToCart(bookId) {
    fetch('${pageContext.request.contextPath}/dashboard', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded'
      },
      body: new URLSearchParams({
        action: 'addToCart',
        bookId: bookId
      })
    })
            .then(response => {
              if (response.ok) {
                alert("✅ Book added to cart!");
              } else if (response.status === 401) {
                alert("⚠️ Please log in to add items to your cart.");
              } else {
                alert("❌ Error adding book to cart");
              }
            })
            .catch(error => {
              console.error('Error:', error);
              alert("❌ Error adding book to cart");
            });
  }
</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
