package com.grocery.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.UserDAO;
import com.grocery.model.User;

public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Allow ?msg=... flash messages from /register, etc.
        String msg = req.getParameter("msg");
        if (msg != null && !msg.isEmpty()) {
            req.setAttribute("message", msg);
        }
        forwardToForm(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = trim(req.getParameter("username"));
        String password = trim(req.getParameter("password"));

        if (isBlank(username) || isBlank(password)) {
            req.setAttribute("error", "Please enter both username and password.");
            req.setAttribute("username", username);
            forwardToForm(req, resp);
            return;
        }

        User user = userDAO.getUserByUsernameAndPassword(username, password);
        if (user == null) {
            req.setAttribute("error", "Invalid username or password.");
            req.setAttribute("username", username);
            forwardToForm(req, resp);
            return;
        }

        HttpSession session = req.getSession(true);
        session.setAttribute("user", user);
        session.setAttribute("role", user.getUserRole());

        if (User.ROLE_ADMIN.equalsIgnoreCase(user.getUserRole())) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
        } else {
            resp.sendRedirect(req.getContextPath() + "/customer/index");
        }
    }

    private void forwardToForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/login.jsp");
        rd.forward(req, resp);
    }

    private static String trim(String s) {
        return s == null ? null : s.trim();
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
