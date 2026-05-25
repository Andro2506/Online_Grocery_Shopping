<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String error    = (String) request.getAttribute("error");
    String username = (String) request.getAttribute("username");
    String email    = (String) request.getAttribute("email");
    String fullName = (String) request.getAttribute("full_name");
    String contact  = (String) request.getAttribute("contact");
    String address  = (String) request.getAttribute("address");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Register - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <div class="page-card auth-card" style="max-width: 600px;">
            <h2>Create Account</h2>

            <% if (error != null) { %>
                <div class="alert alert-danger flash-message"><%= error %></div>
            <% } %>

            <form method="post" action="<%= ctx %>/register">
                <div class="mb-3">
                    <label class="form-label">Full Name *</label>
                    <input type="text" name="full_name" class="form-control" required
                           value="<%= fullName == null ? "" : fullName %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Username *</label>
                    <input type="text" name="username" class="form-control" required
                           value="<%= username == null ? "" : username %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Email *</label>
                    <input type="email" name="email" class="form-control" required
                           value="<%= email == null ? "" : email %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Password *</label>
                    <input type="password" name="password" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Contact Number</label>
                    <input type="text" name="contact" class="form-control"
                           value="<%= contact == null ? "" : contact %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <textarea name="address" class="form-control" rows="2"><%= address == null ? "" : address %></textarea>
                </div>
                <button type="submit" class="btn btn-grocery w-100">Register</button>
            </form>

            <p class="text-center mt-3 mb-0">
                Already have an account?
                <a href="<%= ctx %>/login">Login here</a>
            </p>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
