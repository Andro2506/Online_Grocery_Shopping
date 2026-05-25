package com.grocery.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.grocery.model.Wishlist;

/**
 * JDBC DAO for the wishlist (cart) table.
 */
public class WishlistDAO {

    private static final String SELECT_EXISTING_SQL =
        "SELECT wishlist_id, quantity FROM wishlist WHERE user_id = ? AND product_id = ?";

    private static final String INCREMENT_QTY_SQL =
        "UPDATE wishlist SET quantity = quantity + 1 WHERE wishlist_id = ?";

    private static final String INSERT_SQL =
        "INSERT INTO wishlist (user_id, product_id, quantity) VALUES (?, ?, 1)";

    private static final String SELECT_BY_USER_SQL =
        "SELECT w.wishlist_id, w.user_id, w.product_id, w.quantity, "
        + "       p.product_name, p.price "
        + "FROM wishlist w "
        + "JOIN products p ON p.product_id = w.product_id "
        + "WHERE w.user_id = ? "
        + "ORDER BY w.wishlist_id ASC";

    private static final String UPDATE_QTY_SQL =
        "UPDATE wishlist SET quantity = ? WHERE wishlist_id = ?";

    private static final String DELETE_SQL =
        "DELETE FROM wishlist WHERE wishlist_id = ? AND user_id = ?";

    /**
     * If the (user, product) pair already exists, increment its quantity by 1.
     * Otherwise insert a new row with quantity = 1.
     */
    public boolean addToWishlist(int userId, int productId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement check = conn.prepareStatement(SELECT_EXISTING_SQL)) {
            check.setInt(1, userId);
            check.setInt(2, productId);
            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    int wishlistId = rs.getInt("wishlist_id");
                    try (PreparedStatement inc = conn.prepareStatement(INCREMENT_QTY_SQL)) {
                        inc.setInt(1, wishlistId);
                        return inc.executeUpdate() == 1;
                    }
                }
            }
            try (PreparedStatement ins = conn.prepareStatement(INSERT_SQL)) {
                ins.setInt(1, userId);
                ins.setInt(2, productId);
                return ins.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Wishlist> getWishlistByUser(int userId) {
        List<Wishlist> items = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_USER_SQL)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Wishlist w = new Wishlist();
                    w.setWishlistId(rs.getInt("wishlist_id"));
                    w.setUserId(rs.getInt("user_id"));
                    w.setProductId(rs.getInt("product_id"));
                    w.setQuantity(rs.getInt("quantity"));
                    w.setProductName(rs.getString("product_name"));
                    w.setPrice(rs.getDouble("price"));
                    items.add(w);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
        return items;
    }

    public boolean updateQuantity(int wishlistId, int quantity) {
        if (quantity < 1) {
            return false;
        }
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_QTY_SQL)) {
            ps.setInt(1, quantity);
            ps.setInt(2, wishlistId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deletes only when wishlistId belongs to the given userId.
     * Returns false when no row was deleted (either missing or owned
     * by a different user).
     */
    public boolean removeFromWishlist(int wishlistId, int userId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, wishlistId);
            ps.setInt(2, userId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
