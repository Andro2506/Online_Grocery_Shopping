package com.grocery.servlet;

import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.WishlistDAO;
import com.grocery.model.User;
import com.grocery.model.Wishlist;

public class UpdateWishlistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final WishlistDAO wishlistDAO = new WishlistDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/customer/wishlist");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Integer wishlistId = parseInt(req.getParameter("wishlistId"));
        Integer quantity = parseInt(req.getParameter("quantity"));

        String message;
        if (wishlistId == null || quantity == null) {
            message = "Invalid request.";
        } else if (quantity < 1) {
            message = "Quantity must be at least 1.";
        } else if (!ownsItem(user.getUserId(), wishlistId)) {
            message = "Item not found in your wishlist.";
        } else {
            boolean ok = wishlistDAO.updateQuantity(wishlistId, quantity);
            message = ok ? "Product updated successfully!" : "Could not update product.";
        }

        resp.sendRedirect(req.getContextPath()
            + "/customer/wishlist?msg=" + URLEncoder.encode(message, "UTF-8"));
    }

    private boolean ownsItem(int userId, int wishlistId) {
        for (Wishlist w : wishlistDAO.getWishlistByUser(userId)) {
            if (w.getWishlistId() == wishlistId) {
                return true;
            }
        }
        return false;
    }

    private static Integer parseInt(String s) {
        if (s == null || s.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
