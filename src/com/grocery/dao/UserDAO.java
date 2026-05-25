package com.grocery.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.grocery.model.User;

/**
 * JDBC DAO for the users table.
 * Handles registration of customers, creation of admins and lookup
 * by credentials / uniqueness checks.
 */
public class UserDAO {

    private static final String INSERT_SQL =
        "INSERT INTO users (username, password, email, full_name, contact, address, user_role) "
        + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_BY_CREDS =
        "SELECT user_id, username, password, email, full_name, contact, address, user_role "
        + "FROM users WHERE username = ? AND password = ?";

    private static final String COUNT_BY_EMAIL =
        "SELECT COUNT(*) FROM users WHERE email = ?";

    private static final String COUNT_BY_USERNAME =
        "SELECT COUNT(*) FROM users WHERE username = ?";

    /** Insert a new customer (user_role forced to 'customer'). */
    public boolean registerUser(User user) {
        return insertWithRole(user, User.ROLE_CUSTOMER);
    }

    /** Insert a new admin (user_role forced to 'admin'). */
    public boolean addAdmin(User user) {
        return insertWithRole(user, User.ROLE_ADMIN);
    }

    private boolean insertWithRole(User user, String role) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getFullName());
            ps.setString(5, user.getContact());
            ps.setString(6, user.getAddress());
            ps.setString(7, role);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Returns the matching User or null if credentials are invalid. */
    public User getUserByUsernameAndPassword(String username, String password) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_CREDS)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean isEmailExists(String email) {
        return countMatches(COUNT_BY_EMAIL, email) > 0;
    }

    public boolean isUsernameExists(String username) {
        return countMatches(COUNT_BY_USERNAME, username) > 0;
    }

    private int countMatches(String sql, String value) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, value);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setUserId(rs.getInt("user_id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setEmail(rs.getString("email"));
        u.setFullName(rs.getString("full_name"));
        u.setContact(rs.getString("contact"));
        u.setAddress(rs.getString("address"));
        u.setUserRole(rs.getString("user_role"));
        return u;
    }
}
