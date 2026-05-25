<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String error       = (String) request.getAttribute("error");
    String success     = (String) request.getAttribute("success");
    String productName = (String) request.getAttribute("product_name");
    String description = (String) request.getAttribute("description");
    String company     = (String) request.getAttribute("company_name");
    String price       = (String) request.getAttribute("price");
    String stock       = (String) request.getAttribute("stock");
    String category    = (String) request.getAttribute("category");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Product - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="page-card" style="max-width: 720px; margin: 32px auto;">
            <h2 class="mb-4">Add New Product</h2>

            <% if (error != null) { %>
                <div class="alert alert-danger"><%= error %></div>
            <% } %>
            <% if (success != null) { %>
                <div class="alert alert-success"><%= success %></div>
                <script>alert('<%= success %>');</script>
            <% } %>

            <form method="post" action="<%= ctx %>/admin/add-product">
                <div class="mb-3">
                    <label class="form-label">Product Name *</label>
                    <input type="text" name="product_name" class="form-control" required
                           value="<%= productName == null ? "" : productName %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Description *</label>
                    <textarea name="description" class="form-control" rows="3" required><%= description == null ? "" : description %></textarea>
                </div>
                <div class="mb-3">
                    <label class="form-label">Company Name *</label>
                    <input type="text" name="company_name" class="form-control" required
                           value="<%= company == null ? "" : company %>">
                </div>
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Price (max 100000) *</label>
                        <input type="number" step="0.01" min="0.01" max="100000" name="price"
                               class="form-control" required
                               value="<%= price == null ? "" : price %>">
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Stock *</label>
                        <input type="number" min="0" name="stock" class="form-control" required
                               value="<%= stock == null ? "" : stock %>">
                    </div>
                </div>
                <div class="mb-3">
                    <label class="form-label">Category</label>
                    <input type="text" name="category" class="form-control"
                           value="<%= category == null ? "" : category %>">
                </div>
                <button type="submit" class="btn btn-grocery">Add Product</button>
                <a href="<%= ctx %>/admin/products" class="btn btn-secondary">View All Products</a>
            </form>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
