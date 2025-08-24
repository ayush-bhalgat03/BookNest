<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>User Profile</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body { background-color: #f8f9fa; }
    .profile-card { max-width: 600px; margin: 40px auto; }
    .profile-header { background-color: #343a40; color: #fff; padding: 20px; border-top-left-radius: .5rem; border-top-right-radius: .5rem; }
    .profile-body { padding: 20px; background-color: #fff; border-bottom-left-radius: .5rem; border-bottom-right-radius: .5rem; }
    .profile-label { font-weight: 600; }
  </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="#">BookNest</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navMenu" aria-controls="navMenu" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navMenu">
      <ul class="navbar-nav ms-auto">
        <li class="nav-item">
          <a class="nav-link" href="dashboard">Dashboard</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="logout">Logout</a>
        </li>
      </ul>
    </div>
  </div>
</nav>

<div class="profile-card card shadow-sm">
  <div class="profile-header text-center">
    <h3>User Profile</h3>
  </div>
  <div class="profile-body">
    <c:if test="${not empty user}">
      <div class="row mb-3">
        <div class="col-sm-4 profile-label">User ID:</div>
        <div class="col-sm-8">${user.userId}</div>
      </div>
      <div class="row mb-3">
        <div class="col-sm-4 profile-label">Username:</div>
        <div class="col-sm-8">${user.username}</div>
      </div>
      <div class="row mb-3">
        <div class="col-sm-4 profile-label">Email:</div>
        <div class="col-sm-8">${user.email}</div>
      </div>
      <div class="row mb-3">
        <div class="col-sm-4 profile-label">Password:</div>
        <div class="col-sm-8"><small class="text-muted">${user.password}</small></div>
      </div>
      <div class="row mb-3">
        <div class="col-sm-4 profile-label">Role:</div>
        <div class="col-sm-8">
          <span class="badge bg-primary text-uppercase">${user.role}</span>
        </div>
      </div>
      <div class="text-center">
        <a href="dashboard" class="btn btn-secondary">Back to Dashboard</a>
      </div>
    </c:if>
    <c:if test="${empty user}">
      <div class="alert alert-warning text-center">User details not found.</div>
      <div class="text-center"><a href="dashboard" class="btn btn-secondary">Back to Dashboard</a></div>
    </c:if>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
