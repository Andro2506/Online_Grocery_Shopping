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

public class RemoveFromWishlistServlet extends HttpServlet {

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
        String message;
        if (wishlistId == null) {
            message = "Invalid request.";
        } else {
            // The DAO's WHERE clause enforces user_id ownership at the SQL layer
            boolean ok = wishlistDAO.removeFromWishlist(wishlistId, user.getUserId());
            message = ok
                ? "Product removed from cart successfully!"
                : "Could not remove the item.";
        }

        resp.sendRedirect(req.getContextPath()
            + "/customer/wishlist?msg=" + URLEncoder.encode(message, "UTF-8"));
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
