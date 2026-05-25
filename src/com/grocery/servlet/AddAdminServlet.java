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
 * Allows an authenticated admin to add another admin account.
 * user_role is hardcoded as "admin" (never read from form).
 *
 * SessionFilter has already enforced that only admins can hit this URL.
 */
public class AddAdminServlet extends HttpServlet {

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

        String username = trim(req.getParameter("username"));
        String password = trim(req.getParameter("password"));
        String email    = trim(req.getParameter("email"));
        String fullName = trim(req.getParameter("full_name"));
        String contact  = trim(req.getParameter("contact"));
        String address  = trim(req.getParameter("address"));

        if (isBlank(username) || isBlank(password) || isBlank(email) || isBlank(fullName)) {
            req.setAttribute("error", "All fields marked required must be filled in.");
            preserve(req, username, email, fullName, contact, address);
            forwardToForm(req, resp);
            return;
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            req.setAttribute("error", "Please enter a valid email address.");
            preserve(req, username, email, fullName, contact, address);
            forwardToForm(req, resp);
            return;
        }
        if (userDAO.isUsernameExists(username)) {
            req.setAttribute("error", "Username is already taken.");
            preserve(req, username, email, fullName, contact, address);
            forwardToForm(req, resp);
            return;
        }
        if (userDAO.isEmailExists(email)) {
            req.setAttribute("error", "Email already registered.");
            preserve(req, username, email, fullName, contact, address);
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
        u.setUserRole(User.ROLE_ADMIN); // hardcoded

        boolean ok = userDAO.addAdmin(u);
        if (!ok) {
            req.setAttribute("error", "Could not add admin. Please try again.");
            preserve(req, username, email, fullName, contact, address);
        } else {
            // success: clear the form and show confirmation
            req.setAttribute("success", "Admin added successfully.");
        }
        forwardToForm(req, resp);
    }

    private void preserve(HttpServletRequest req,
                          String username, String email, String fullName,
                          String contact, String address) {
        req.setAttribute("username", username);
        req.setAttribute("email", email);
        req.setAttribute("full_name", fullName);
        req.setAttribute("contact", contact);
        req.setAttribute("address", address);
    }

    private void forwardToForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/admin/add-admin.jsp");
        rd.forward(req, resp);
    }

    private static String trim(String s) {
        return s == null ? null : s.trim();
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
