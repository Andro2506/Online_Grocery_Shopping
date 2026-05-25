<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.grocery.model.User" %>
<%
    User profileUser = (User) request.getAttribute("profileUser");
    if (profileUser == null) {
        profileUser = (User) session.getAttribute("user");
    }
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Profile - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="page-card" style="max-width: 720px; margin: 32px auto;">
            <h2 class="mb-4">My Profile</h2>

            <% if (profileUser == null) { %>
                <div class="alert alert-warning">No profile information available.</div>
            <% } else { %>
                <table class="table">
                    <tbody>
                        <tr>
                            <th style="width: 40%;">Full Name</th>
                            <td><%= profileUser.getFullName() %></td>
                        </tr>
                        <tr>
                            <th>Username</th>
                            <td><%= profileUser.getUsername() %></td>
                        </tr>
                        <tr>
                            <th>Email</th>
                            <td><%= profileUser.getEmail() %></td>
                        </tr>
                        <tr>
                            <th>Contact</th>
                            <td><%= profileUser.getContact() == null ? "-" : profileUser.getContact() %></td>
                        </tr>
                        <tr>
                            <th>Address</th>
                            <td><%= profileUser.getAddress() == null ? "-" : profileUser.getAddress() %></td>
                        </tr>
                        <tr>
                            <th>Role</th>
                            <td><%= profileUser.getUserRole() %></td>
                        </tr>
                    </tbody>
                </table>
            <% } %>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
