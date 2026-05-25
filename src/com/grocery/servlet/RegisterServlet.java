package com.grocery.servlet;

import java.io.IOException;
import java.util.regex.Pattern;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.grocery.dao.UserDAO;
import com.grocery.model.User;

/**
 * Customer self-registration. Always inserts user_role = "customer".
 * Admin accounts are NEVER created from this URL.
 */
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        forwardToForm(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username  = trim(req.getParameter("username"));
        String password  = trim(req.getParameter("password"));
        String email     = trim(req.getParameter("email"));
        String fullName  = trim(req.getParameter("full_name"));
        String contact   = trim(req.getParameter("contact"));
        String address   = trim(req.getParameter("address"));

        // Re-fill the form on errors
        req.setAttribute("username", username);
        req.setAttribute("email", email);
        req.setAttribute("full_name", fullName);
        req.setAttribute("contact", contact);
        req.setAttribute("address", address);

        String error = validate(username, password, email, fullName);
        if (error != null) {
            req.setAttribute("error", error);
            forwardToForm(req, resp);
            return;
        }

        if (userDAO.isUsernameExists(username)) {
            req.setAttribute("error", "Username is already taken.");
            forwardToForm(req, resp);
            return;
        }
        if (userDAO.isEmailExists(email)) {
            req.setAttribute("error", "Email already registered.");
            forwardToForm(req, resp);
            return;
        }

        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setEmail(email);
        u.setFullName(fullName);
        u.setContact(contact);
        u.setAddress(address);
        u.setUserRole(User.ROLE_CUSTOMER); // hardcoded

        boolean ok = userDAO.registerUser(u);
        if (!ok) {
            req.setAttribute("error", "Registration failed. Please try again.");
            forwardToForm(req, resp);
            return;
        }

        // Pass success message via redirect-friendly query param
        resp.sendRedirect(req.getContextPath()
            + "/login?msg=" + java.net.URLEncoder.encode(
                "Registration successful. Please login.", "UTF-8"));
    }

    private String validate(String username, String password, String email, String fullName) {
        if (isBlank(username) || isBlank(password) || isBlank(email) || isBlank(fullName)) {
            return "All fields marked required must be filled in.";
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            return "Please enter a valid email address.";
        }
        return null;
    }

    private void forwardToForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/register.jsp");
        rd.forward(req, resp);
    }

    private static String trim(String s) {
        return s == null ? null : s.trim();
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
