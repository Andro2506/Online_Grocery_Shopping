<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.grocery.model.Product, com.grocery.model.User" %>
<%
    User customer = (User) session.getAttribute("user");
    List<Product> products = (List<Product>) request.getAttribute("productList");
    String searchQuery = (String) request.getAttribute("searchQuery");
    String success = (String) request.getAttribute("success");
    String info = (String) request.getAttribute("info");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="welcome-banner">
            <h3>Welcome, <%= customer == null ? "Customer" : customer.getFullName() %></h3>
            <p class="mb-0">Browse our catalogue and add your favourites to the wishlist.</p>
        </div>

        <% if (success != null) { %>
            <div class="alert alert-success"><%= success %></div>
            <script>alert('<%= success %>');</script>
        <% } %>
        <% if (info != null) { %>
            <div class="alert alert-info"><%= info %></div>
        <% } %>

        <div class="page-card">
            <form class="row g-2 search-bar" method="get" action="<%= ctx %>/customer/search">
                <div class="col">
                    <input type="text" name="query" class="form-control"
                           placeholder="Search by product name..."
                           value="<%= searchQuery == null ? "" : searchQuery %>">
                </div>
                <div class="col-auto">
                    <button type="submit" class="btn btn-grocery">Search</button>
                </div>
                <% if (searchQuery != null && !searchQuery.isEmpty()) { %>
                    <div class="col-auto">
                        <a href="<%= ctx %>/customer/index" class="btn btn-outline-secondary">Clear</a>
                    </div>
                <% } %>
            </form>

            <% if (products == null || products.isEmpty()) { %>
                <div class="alert alert-warning mb-0">No products available.</div>
            <% } else { %>
                <div class="table-responsive">
                    <table class="table table-striped align-middle">
                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Company</th>
                                <th>Price</th>
                                <th>Stock</th>
                                <th>Category</th>
                                <th class="text-center">Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (Product p : products) { %>
                                <tr>
                                    <td><%= p.getProductName() %></td>
                                    <td><%= p.getCompanyName() %></td>
                                    <td><%= String.format("%.2f", p.getPrice()) %></td>
                                    <td><%= p.getStock() %></td>
                                    <td><%= p.getCategory() == null ? "" : p.getCategory() %></td>
                                    <td class="text-center">
                                        <form method="post" action="<%= ctx %>/customer/add-wishlist">
                                            <input type="hidden" name="productId"
                                                   value="<%= p.getProductId() %>">
                                            <button type="submit" class="btn btn-sm btn-grocery"
                                                <%= p.getStock() <= 0 ? "disabled" : "" %>>
                                                <%= p.getStock() <= 0 ? "Out of stock" : "Add to Wishlist" %>
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            <% } %>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
