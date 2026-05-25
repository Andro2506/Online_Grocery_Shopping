package com.grocery.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;

public class AddProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        forwardToForm(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name        = trim(req.getParameter("product_name"));
        String description = trim(req.getParameter("description"));
        String company     = trim(req.getParameter("company_name"));
        String priceStr    = trim(req.getParameter("price"));
        String stockStr    = trim(req.getParameter("stock"));
        String category    = trim(req.getParameter("category"));

        // Re-fill on error
        req.setAttribute("product_name", name);
        req.setAttribute("description", description);
        req.setAttribute("company_name", company);
        req.setAttribute("price", priceStr);
        req.setAttribute("stock", stockStr);
        req.setAttribute("category", category);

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
            forwardToForm(req, resp);
            return;
        }
        if (stock < 0) {
            req.setAttribute("error", "Stock cannot be negative.");
            forwardToForm(req, resp);
            return;
        }

        Product p = new Product();
        p.setProductName(name);
        p.setDescription(description);
        p.setCompanyName(company);
        p.setPrice(price);
        p.setStock(stock);
        p.setCategory(category);

        boolean ok = productDAO.addProduct(p);
        if (!ok) {
            req.setAttribute("error", "Could not add product. Please try again.");
            forwardToForm(req, resp);
            return;
        }

        // Success: clear all the prefill attributes and show alert flag
        req.removeAttribute("product_name");
        req.removeAttribute("description");
        req.removeAttribute("company_name");
        req.removeAttribute("price");
        req.removeAttribute("stock");
        req.removeAttribute("category");
        req.setAttribute("success", "Product created successfully!");
        forwardToForm(req, resp);
    }

    private void forwardToForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/admin/add-product.jsp");
        rd.forward(req, resp);
    }

    private static String trim(String s) {
        return s == null ? null : s.trim();
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
