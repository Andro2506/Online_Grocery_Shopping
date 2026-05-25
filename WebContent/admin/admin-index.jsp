<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.grocery.model.User" %>
<%
    User adminUser = (User) session.getAttribute("user");
    Integer totalProducts = (Integer) request.getAttribute("totalProducts");
    if (totalProducts == null) totalProducts = 0;
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="welcome-banner">
            <h3>Welcome, <%= adminUser == null ? "Admin" : adminUser.getFullName() %></h3>
            <p class="mb-0">You are signed in as an administrator.</p>
        </div>

        <div class="row">
            <div class="col-md-4">
                <div class="page-card text-center">
                    <h5>Total Products</h5>
                    <p class="display-5 mb-0"><%= totalProducts %></p>
                </div>
            </div>
            <div class="col-md-8">
                <div class="page-card">
                    <h5>Quick Actions</h5>
                    <a class="btn btn-grocery m-1" href="<%= ctx %>/admin/add-product">Add Product</a>
                    <a class="btn btn-grocery m-1" href="<%= ctx %>/admin/products">View Products</a>
                    <a class="btn btn-grocery m-1" href="<%= ctx %>/admin/add-admin">Add Admin</a>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
