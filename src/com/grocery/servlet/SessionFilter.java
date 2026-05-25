package com.grocery.servlet;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.model.User;

/**
 * Session-guard filter mapped to /*.
 *
 * Whitelist:
 *   - /, /index.jsp, /login, /register
 *   - any URL under /css/ or /js/
 *
 * Behaviour:
 *   - missing session/user -> redirect to /login
 *   - /admin/* requires user_role = "admin"
 *   - /customer/* requires user_role = "customer"
 */
public class SessionFilter implements Filter {

    private static final Set<String> PUBLIC_PATHS = new HashSet<>(Arrays.asList(
        "/", "/index.jsp", "/login", "/register", "/logout"
    ));

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // no-op
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String contextPath = req.getContextPath();
        String fullUri = req.getRequestURI();
        String path = fullUri.substring(contextPath.length());
        if (path.isEmpty()) {
            path = "/";
        }

        // 1) Public paths and static resources are always allowed
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        // 2) Require an authenticated session
        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");
        if (user == null) {
            res.sendRedirect(contextPath + "/login");
            return;
        }

        String role = (String) session.getAttribute("role");
        if (role == null) {
            role = user.getUserRole();
        }

        // 3) Role-based access for /admin/* and /customer/*
        if (path.startsWith("/admin/")) {
            if (!User.ROLE_ADMIN.equalsIgnoreCase(role)) {
                res.sendRedirect(contextPath + "/customer/index");
                return;
            }
        } else if (path.startsWith("/customer/")) {
            if (!User.ROLE_CUSTOMER.equalsIgnoreCase(role)) {
                res.sendRedirect(contextPath + "/admin/dashboard");
                return;
            }
        }

        chain.doFilter(request, response);
    }

    private boolean isPublicPath(String path) {
        if (PUBLIC_PATHS.contains(path)) {
            return true;
        }
        return path.startsWith("/css/")
            || path.startsWith("/js/")
            || path.startsWith("/images/")
            || path.endsWith(".ico");
    }

    @Override
    public void destroy() {
        // no-op
    }
}
