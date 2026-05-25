package com.grocery.servlet;

import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.grocery.dao.ProductDAO;

/**
 * Deletes a product by id. Also cascades to wishlist rows referencing
 * the product (handled inside ProductDAO.deleteProduct).
 *
 * Accepts POST only.
 */
public class DeleteProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Disallow GET deletes
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idStr = req.getParameter("productId");
        if (idStr == null || idStr.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/products");
            return;
        }
        int id;
        try {
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/products");
            return;
        }

        boolean ok = productDAO.deleteProduct(id);
        String message = ok ? "Product deleted successfully!" : "Could not delete product.";
        resp.sendRedirect(req.getContextPath()
            + "/admin/products?msg=" + URLEncoder.encode(message, "UTF-8"));
    }
}
