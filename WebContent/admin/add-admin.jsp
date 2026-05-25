<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String error    = (String) request.getAttribute("error");
    String success  = (String) request.getAttribute("success");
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
    <title>Add Admin - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="page-card" style="max-width: 720px; margin: 32px auto;">
            <h2 class="mb-4">Add New Admin</h2>

            <% if (error != null) { %>
                <div class="alert alert-danger"><%= error %></div>
            <% } %>
            <% if (success != null) { %>
                <div class="alert alert-success"><%= success %></div>
                <script>alert('<%= success %>');</script>
            <% } %>

            <form method="post" action="<%= ctx %>/admin/add-admin">
                <div class="mb-3">
                    <label class="form-label">Full Name *</label>
                    <input type="text" name="full_name" class="form-control" required
                           value="<%= success != null ? "" : (fullName == null ? "" : fullName) %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Username *</label>
                    <input type="text" name="username" class="form-control" required
                           value="<%= success != null ? "" : (username == null ? "" : username) %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Email *</label>
                    <input type="email" name="email" class="form-control" required
                           value="<%= success != null ? "" : (email == null ? "" : email) %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Password *</label>
                    <input type="password" name="password" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Contact Number</label>
                    <input type="text" name="contact" class="form-control"
                           value="<%= success != null ? "" : (contact == null ? "" : contact) %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <textarea name="address" class="form-control" rows="2"><%= success != null ? "" : (address == null ? "" : address) %></textarea>
                </div>
                <button type="submit" class="btn btn-grocery">Create Admin</button>
                <a href="<%= ctx %>/admin/dashboard" class="btn btn-secondary">Cancel</a>
            </form>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
