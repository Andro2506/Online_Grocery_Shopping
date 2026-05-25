package com.grocery.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.WishlistDAO;
import com.grocery.model.User;
import com.grocery.model.Wishlist;

public class WishlistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final WishlistDAO wishlistDAO = new WishlistDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        List<Wishlist> items = wishlistDAO.getWishlistByUser(user.getUserId());
        double total = 0d;
        for (Wishlist w : items) {
            total += w.getSubtotal();
        }
        req.setAttribute("wishlistItems", items);
        req.setAttribute("wishlistTotal", total);

        String msg = req.getParameter("msg");
        if (msg != null && !msg.isEmpty()) {
            req.setAttribute("success", msg);
        }

        RequestDispatcher rd = req.getRequestDispatcher("/customer/wishlist.jsp");
        rd.forward(req, resp);
    }
}
