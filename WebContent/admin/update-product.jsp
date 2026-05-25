<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.grocery.model.Product" %>
<%
    Product product = (Product) request.getAttribute("product");
    String error = (String) request.getAttribute("error");
    String ctx = request.getContextPath();
    if (product == null) {
        response.sendRedirect(ctx + "/admin/products");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Update Product - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="page-card" style="max-width: 720px; margin: 32px auto;">
            <h2 class="mb-4">Update Product #<%= product.getProductId() %></h2>

            <% if (error != null) { %>
                <div class="alert alert-danger"><%= error %></div>
            <% } %>

            <form method="post" action="<%= ctx %>/admin/update-product">
                <input type="hidden" name="product_id" value="<%= product.getProductId() %>">

                <div class="mb-3">
                    <label class="form-label">Product Name *</label>
                    <input type="text" name="product_name" class="form-control" required
                           value="<%= product.getProductName() == null ? "" : product.getProductName() %>">
                </div>
                <div class="mb-3">
                    <label class="form-label">Description *</label>
                    <textarea name="description" class="form-control" rows="3" required><%= product.getDescription() == null ? "" : product.getDescription() %></textarea>
                </div>
                <div class="mb-3">
                    <label class="form-label">Company Name *</label>
                    <input type="text" name="company_name" class="form-control" required
                           value="<%= product.getCompanyName() == null ? "" : product.getCompanyName() %>">
                </div>
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Price (max 100000) *</label>
                        <input type="number" step="0.01" min="0.01" max="100000" name="price"
                               class="form-control" required
                               value="<%= product.getPrice() %>">
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Stock *</label>
                        <input type="number" min="0" name="stock" class="form-control" required
                               value="<%= product.getStock() %>">
                    </div>
                </div>
                <div class="mb-3">
                    <label class="form-label">Category</label>
                    <input type="text" name="category" class="form-control"
                           value="<%= product.getCategory() == null ? "" : product.getCategory() %>">
                </div>
                <button type="submit" class="btn btn-grocery">Update Product</button>
                <a href="<%= ctx %>/admin/products" class="btn btn-secondary">Cancel</a>
            </form>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
