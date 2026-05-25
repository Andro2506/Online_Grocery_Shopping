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

public class SearchProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String query = req.getParameter("query");
        String trimmed = (query == null) ? "" : query.trim();

        List<Product> products;
        if (trimmed.isEmpty()) {
            products = productDAO.getAllProducts();
        } else {
            products = productDAO.searchProducts(trimmed);
        }

        req.setAttribute("productList", products);
        req.setAttribute("searchQuery", trimmed);
        if (!trimmed.isEmpty() && products.isEmpty()) {
            req.setAttribute("info", "No products found.");
        }

        RequestDispatcher rd = req.getRequestDispatcher("/customer/customer-index.jsp");
        rd.forward(req, resp);
    }
}
