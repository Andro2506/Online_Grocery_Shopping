<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.grocery.model.User" %>
<%
    String navRole = (String) session.getAttribute("role");
    User navUser = (User) session.getAttribute("user");
    String ctx = request.getContextPath();
%>
<nav class="navbar navbar-expand-lg navbar-dark bg-grocery">
    <div class="container">
        <a class="navbar-brand" href="<%= ctx %>/">Grocery Store</a>

        <button class="navbar-toggler" type="button"
                data-bs-toggle="collapse" data-bs-target="#mainNav"
                aria-controls="mainNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mainNav">
            <ul class="navbar-nav me-auto">
                <% if ("admin".equalsIgnoreCase(navRole)) { %>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/admin/dashboard">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/admin/add-product">Add Product</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/admin/products">View Products</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/admin/add-admin">Add Admin</a>
                    </li>
                <% } else if ("customer".equalsIgnoreCase(navRole)) { %>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/customer/index">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/customer/wishlist">Wishlist</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/customer/profile">Profile</a>
                    </li>
                <% } %>
            </ul>
            <ul class="navbar-nav">
                <% if (navUser != null) { %>
                    <li class="nav-item">
                        <span class="nav-link disabled">
                            Hi, <%= navUser.getFullName() %>
                        </span>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= ctx %>/logout">Logout</a>
                    </li>
                <% } %>
            </ul>
        </div>
    </div>
</nav>
