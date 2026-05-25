package com.grocery.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/**
 * ServletContextListener that runs at application startup:
 *  - initialises {@link DBConnection} with the ServletContext
 *  - creates the users / products / wishlist tables if missing
 *  - seeds the super admin (root / root) using INSERT OR IGNORE
 *
 * Registered in web.xml as a &lt;listener&gt;.
 */
public class DBInitializer implements ServletContextListener {

    private static final String CREATE_USERS_SQL =
        "CREATE TABLE IF NOT EXISTS users ("
        + "  user_id    INTEGER PRIMARY KEY AUTOINCREMENT,"
        + "  username   TEXT NOT NULL UNIQUE,"
        + "  password   TEXT NOT NULL,"
        + "  email      TEXT NOT NULL UNIQUE,"
        + "  full_name  TEXT NOT NULL,"
        + "  contact    TEXT,"
        + "  address    TEXT,"
        + "  user_role  TEXT NOT NULL DEFAULT 'customer'"
        + ")";

    private static final String CREATE_PRODUCTS_SQL =
        "CREATE TABLE IF NOT EXISTS products ("
        + "  product_id    INTEGER PRIMARY KEY AUTOINCREMENT,"
        + "  product_name  TEXT NOT NULL,"
        + "  description   TEXT NOT NULL,"
        + "  company_name  TEXT NOT NULL,"
        + "  price         REAL NOT NULL CHECK(price <= 100000),"
        + "  stock         INTEGER NOT NULL DEFAULT 0,"
        + "  category      TEXT"
        + ")";

    private static final String CREATE_WISHLIST_SQL =
        "CREATE TABLE IF NOT EXISTS wishlist ("
        + "  wishlist_id  INTEGER PRIMARY KEY AUTOINCREMENT,"
        + "  user_id      INTEGER NOT NULL,"
        + "  product_id   INTEGER NOT NULL,"
        + "  quantity     INTEGER NOT NULL DEFAULT 1,"
        + "  FOREIGN KEY (user_id) REFERENCES users(user_id),"
        + "  FOREIGN KEY (product_id) REFERENCES products(product_id)"
        + ")";

    private static final String SEED_ROOT_ADMIN_SQL =
        "INSERT OR IGNORE INTO users (username, password, email, full_name, user_role) "
        + "VALUES ('root', 'root', 'root@grocery.com', 'Super Admin', 'admin')";

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        DBConnection.init(ctx);

        Connection conn = null;
        Statement st = null;
        try {
            conn = DBConnection.getConnection();
            st = conn.createStatement();
            st.executeUpdate(CREATE_USERS_SQL);
            st.executeUpdate(CREATE_PRODUCTS_SQL);
            st.executeUpdate(CREATE_WISHLIST_SQL);
            st.executeUpdate(SEED_ROOT_ADMIN_SQL);
            ctx.log("[DBInitializer] Database initialised at " + DBConnection.getDbPath());
        } catch (SQLException e) {
            ctx.log("[DBInitializer] Failed to initialise database", e);
            throw new RuntimeException("Failed to initialise database", e);
        } finally {
            closeQuietly(st);
            closeQuietly(conn);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // SQLite has no pooled resources to release here.
    }

    private static void closeQuietly(AutoCloseable c) {
        if (c == null) {
            return;
        }
        try {
            c.close();
        } catch (Exception ignored) {
            // intentionally swallowed during shutdown
        }
    }
}
