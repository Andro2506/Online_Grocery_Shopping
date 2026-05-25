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

public class AddToWishlistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final WishlistDAO wishlistDAO = new WishlistDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // No GET form; bounce to customer index
        resp.sendRedirect(req.getContextPath() + "/customer/index");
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

        String idStr = req.getParameter("productId");
        if (idStr == null || idStr.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/customer/index");
            return;
        }
        int productId;
        try {
            productId = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/customer/index");
            return;
        }

        boolean ok = wishlistDAO.addToWishlist(user.getUserId(), productId);
        String msg = ok
            ? "Product added successfully!"
            : "Could not add the product to your wishlist.";
        resp.sendRedirect(req.getContextPath()
            + "/customer/index?msg=" + URLEncoder.encode(msg, "UTF-8"));
    }
}
