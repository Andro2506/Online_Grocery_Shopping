package com.grocery.servlet;

import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;

public class UpdateProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Integer id = parseInt(req.getParameter("id"));
        if (id == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/products");
            return;
        }
        Product p = productDAO.getProductById(id);
        if (p == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/products");
            return;
        }
        req.setAttribute("product", p);
        RequestDispatcher rd = req.getRequestDispatcher("/admin/update-product.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Integer id = parseInt(req.getParameter("product_id"));
        String name        = trim(req.getParameter("product_name"));
        String description = trim(req.getParameter("description"));
        String company     = trim(req.getParameter("company_name"));
        String priceStr    = trim(req.getParameter("price"));
        String stockStr    = trim(req.getParameter("stock"));
        String category    = trim(req.getParameter("category"));

        if (id == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/products");
            return;
        }

        Product p = new Product();
        p.setProductId(id);
        p.setProductName(name);
        p.setDescription(description);
        p.setCompanyName(company);
        p.setCategory(category);

        // For form-redisplay on validation error
        req.setAttribute("product", p);

        if (isBlank(name) || isBlank(description) || isBlank(company)) {
            req.setAttribute("error", "Product name, description and company are required.");
            forwardToForm(req, resp);
            return;
        }

        double price;
        int stock;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Price must be a number.");
            forwardToForm(req, resp);
            return;
        }
        try {
            stock = Integer.parseInt(stockStr);
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Stock must be a whole number.");
            forwardToForm(req, resp);
            return;
        }
        if (price <= 0 || price > 100000) {
            req.setAttribute("error", "Price must be greater than 0 and at most 100000.");
            p.setPrice(price);
            p.setStock(stock);
            forwardToForm(req, resp);
            return;
        }
        if (stock < 0) {
            req.setAttribute("error", "Stock cannot be negative.");
            p.setPrice(price);
            p.setStock(stock);
            forwardToForm(req, resp);
            return;
        }

        p.setPrice(price);
        p.setStock(stock);

        boolean ok = productDAO.updateProduct(p);
        if (!ok) {
            req.setAttribute("error", "Could not update product. Please try again.");
            forwardToForm(req, resp);
            return;
        }

        String msg = URLEncoder.encode("Product updated successfully!", "UTF-8");
        resp.sendRedirect(req.getContextPath() + "/admin/products?msg=" + msg);
    }

    private void forwardToForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/admin/update-product.jsp");
        rd.forward(req, resp);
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

    private static String trim(String s) {
        return s == null ? null : s.trim();
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
