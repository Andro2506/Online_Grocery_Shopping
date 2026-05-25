package com.grocery.dao;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.servlet.ServletContext;

/**
 * SQLite JDBC connection utility.
 *
 * The DB file path is resolved at runtime from the ServletContext
 * (WEB-INF/grocery.db). Call {@link #init(ServletContext)} once
 * during application startup (DBInitializer does this).
 */
public final class DBConnection {

    private static final String DRIVER_CLASS = "org.sqlite.JDBC";
    private static final String DB_FILE_RELATIVE = "WEB-INF/grocery.db";

    private static String dbPath;
    private static boolean initialized;

    private DBConnection() {
        // utility class
    }

    /**
     * Initialise the connection helper with the given ServletContext.
     * Resolves WEB-INF/grocery.db to an absolute filesystem path.
     */
    public static synchronized void init(ServletContext ctx) {
        if (initialized) {
            return;
        }
        String real = ctx.getRealPath("/" + DB_FILE_RELATIVE);
        if (real == null) {
            // Fallback: use java.io.tmpdir if the container cannot resolve
            real = new File(System.getProperty("java.io.tmpdir"), "grocery.db").getAbsolutePath();
        }
        // Make sure the parent directory exists
        File f = new File(real);
        File parent = f.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        dbPath = real;
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "SQLite JDBC driver not found. "
                + "Please drop sqlite-jdbc-3.2.7.jar into WEB-INF/lib/", e);
        }
        initialized = true;
    }

    /**
     * Return a fresh JDBC Connection to the SQLite database.
     * Caller is responsible for closing the connection.
     */
    public static Connection getConnection() throws SQLException {
        if (!initialized || dbPath == null) {
            throw new SQLException(
                "DBConnection has not been initialised. "
                + "Ensure DBInitializer is registered as a context listener in web.xml.");
        }
        return DriverManager.getConnection("jdbc:sqlite:" + dbPath);
    }

    /** Returns the absolute path of the SQLite DB file (may be null before init). */
    public static String getDbPath() {
        return dbPath;
    }
}
