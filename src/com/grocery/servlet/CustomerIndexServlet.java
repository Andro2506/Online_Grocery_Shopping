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
 * Customer landing page. Loads all products and forwards to
 * customer-index.jsp where they can search and add items to wishlist.
 */
public class CustomerIndexServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Product> products = productDAO.getAllProducts();
        req.setAttribute("productList", products);

        String msg = req.getParameter("msg");
        if (msg != null && !msg.isEmpty()) {
            req.setAttribute("success", msg);
        }

        RequestDispatcher rd = req.getRequestDispatcher("/customer/customer-index.jsp");
        rd.forward(req, resp);
    }
}
