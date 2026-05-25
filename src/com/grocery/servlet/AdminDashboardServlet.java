package com.grocery.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;

/**
 * Admin landing page after login. Shows a quick summary
 * (total products) and forwards to admin-index.jsp.
 *
 * Access control is enforced by SessionFilter (/admin/* requires admin role).
 */
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Product> products = productDAO.getAllProducts();
        req.setAttribute("totalProducts", products.size());
        RequestDispatcher rd = req.getRequestDispatcher("/admin/admin-index.jsp");
        rd.forward(req, resp);
    }
}
