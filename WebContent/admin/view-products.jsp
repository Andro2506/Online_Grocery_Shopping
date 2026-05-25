<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.grocery.model.Product" %>
<%
    List<Product> products = (List<Product>) request.getAttribute("productList");
    String success = (String) request.getAttribute("success");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>All Products - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="page-card">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h2 class="mb-0">All Products</h2>
                <a href="<%= ctx %>/admin/add-product" class="btn btn-grocery">+ Add Product</a>
            </div>

            <% if (success != null) { %>
                <div class="alert alert-success"><%= success %></div>
                <script>alert('<%= success %>');</script>
            <% } %>

            <% if (products == null || products.isEmpty()) { %>
                <div class="alert alert-info">No products yet. Click "Add Product" to create one.</div>
            <% } else { %>
                <div class="table-responsive">
                    <table class="table table-striped align-middle">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Description</th>
                                <th>Company</th>
                                <th>Price</th>
                                <th>Stock</th>
                                <th>Category</th>
                                <th class="text-center">Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (Product p : products) { %>
                                <tr>
                                    <td><%= p.getProductId() %></td>
                                    <td><%= p.getProductName() %></td>
                                    <td><%= p.getDescription() %></td>
                                    <td><%= p.getCompanyName() %></td>
                                    <td><%= String.format("%.2f", p.getPrice()) %></td>
                                    <td><%= p.getStock() %></td>
                                    <td><%= p.getCategory() == null ? "" : p.getCategory() %></td>
                                    <td class="text-center" style="white-space: nowrap;">
                                        <a class="btn btn-sm btn-primary"
                                           href="<%= ctx %>/admin/update-product?id=<%= p.getProductId() %>">
                                            Update
                                        </a>
                                        <form method="post" action="<%= ctx %>/admin/delete-product"
                                              style="display: inline;"
                                              onsubmit="return confirm('Delete this product?');">
                                            <input type="hidden" name="productId" value="<%= p.getProductId() %>">
                                            <button type="submit" class="btn btn-sm btn-danger">Delete</button>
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
