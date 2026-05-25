<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String error = (String) request.getAttribute("error");
    String message = (String) request.getAttribute("message");
    String username = (String) request.getAttribute("username");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <div class="page-card auth-card">
            <h2>Login</h2>

            <% if (error != null) { %>
                <div class="alert alert-danger flash-message"><%= error %></div>
            <% } %>
            <% if (message != null) { %>
                <div class="alert alert-success flash-message"><%= message %></div>
            <% } %>

            <form method="post" action="<%= ctx %>/login">
                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input type="text" name="username" class="form-control" required
                           value="<%= username == null ? "" : username %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control" required>
                </div>
                <button type="submit" class="btn btn-grocery w-100">Login</button>
            </form>

            <p class="text-center mt-3 mb-0">
                Don't have an account?
                <a href="<%= ctx %>/register">Register here</a>
            </p>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
