<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.grocery.model.Wishlist" %>
<%
    List<Wishlist> items = (List<Wishlist>) request.getAttribute("wishlistItems");
    Double totalObj = (Double) request.getAttribute("wishlistTotal");
    double total = totalObj == null ? 0d : totalObj;
    String success = (String) request.getAttribute("success");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Wishlist - Grocery Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= ctx %>/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/navbar.jsp" />

    <div class="container">
        <div class="page-card">
            <h2 class="mb-3">Your Wishlist / Cart</h2>

            <% if (success != null) { %>
                <div class="alert alert-success"><%= success %></div>
                <script>alert('<%= success %>');</script>
            <% } %>

            <% if (items == null || items.isEmpty()) { %>
                <div class="alert alert-info">
                    Your wishlist is empty.
                    <a href="<%= ctx %>/customer/index">Browse products</a>
                </div>
            <% } else { %>
                <div class="table-responsive">
                    <table class="table table-striped align-middle">
                        <thead>
                            <tr>
                                <th>Product</th>
                                <th>Price</th>
                                <th style="width: 220px;">Quantity</th>
                                <th>Subtotal</th>
                                <th class="text-center">Remove</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (Wishlist w : items) { %>
                                <tr>
                                    <td><%= w.getProductName() %></td>
                                    <td><%= String.format("%.2f", w.getPrice()) %></td>
                                    <td>
                                        <form method="post"
                                              action="<%= ctx %>/customer/update-wishlist"
                                              class="d-flex">
                                            <input type="hidden" name="wishlistId"
                                                   value="<%= w.getWishlistId() %>">
                                            <input type="number" name="quantity" min="1"
                                                   class="form-control me-2"
                                                   value="<%= w.getQuantity() %>" required>
                                            <button type="submit" class="btn btn-sm btn-grocery">
                                                Update
                                            </button>
                                        </form>
                                    </td>
                                    <td><%= String.format("%.2f", w.getSubtotal()) %></td>
                                    <td class="text-center">
                                        <form method="post"
                                              action="<%= ctx %>/customer/remove-wishlist"
                                              onsubmit="return confirm('Remove this item from cart?');">
                                            <input type="hidden" name="wishlistId"
                                                   value="<%= w.getWishlistId() %>">
                                            <button type="submit" class="btn btn-sm btn-danger">
                                                Remove
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                            <% } %>
                        </tbody>
                        <tfoot>
                            <tr>
                                <th colspan="3" class="text-end">Total</th>
                                <th colspan="2"><%= String.format("%.2f", total) %></th>
                            </tr>
                        </tfoot>
                    </table>
                </div>
            <% } %>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
