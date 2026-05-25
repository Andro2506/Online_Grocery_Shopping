package com.grocery.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.grocery.model.Product;

/**
 * JDBC DAO for the products table.
 */
public class ProductDAO {

    private static final String INSERT_SQL =
        "INSERT INTO products (product_name, description, company_name, price, stock, category) "
        + "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SELECT_ALL_SQL =
        "SELECT product_id, product_name, description, company_name, price, stock, category "
        + "FROM products ORDER BY product_id ASC";

    private static final String SELECT_BY_ID_SQL =
        "SELECT product_id, product_name, description, company_name, price, stock, category "
        + "FROM products WHERE product_id = ?";

    private static final String UPDATE_SQL =
        "UPDATE products SET product_name = ?, description = ?, company_name = ?, "
        + "price = ?, stock = ?, category = ? WHERE product_id = ?";

    private static final String DELETE_SQL =
        "DELETE FROM products WHERE product_id = ?";

    private static final String DELETE_WISHLIST_BY_PRODUCT_SQL =
        "DELETE FROM wishlist WHERE product_id = ?";

    private static final String SEARCH_SQL =
        "SELECT product_id, product_name, description, company_name, price, stock, category "
        + "FROM products WHERE LOWER(product_name) LIKE ? ORDER BY product_id ASC";

    public boolean addProduct(Product p) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, p.getProductName());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getCompanyName());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStock());
            ps.setString(6, p.getCategory());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
        return products;
    }

    public Product getProductById(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduct(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateProduct(Product p) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, p.getProductName());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getCompanyName());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStock());
            ps.setString(6, p.getCategory());
            ps.setInt(7, p.getProductId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deletes the product and any wishlist rows referencing it.
     * Wrapped in a manual transaction so the two deletes either
     * both succeed or both roll back.
     */
    public boolean deleteProduct(int id) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            try (PreparedStatement wishPs = conn.prepareStatement(DELETE_WISHLIST_BY_PRODUCT_SQL)) {
                wishPs.setInt(1, id);
                wishPs.executeUpdate();
            }
            int rows;
            try (PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
                ps.setInt(1, id);
                rows = ps.executeUpdate();
            }
            conn.commit();
            return rows == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                    // already failing
                }
            }
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ignored) {
                    // ignore on cleanup
                }
            }
        }
    }

    public List<Product> searchProducts(String keyword) {
        List<Product> products = new ArrayList<>();
        String pattern = "%" + (keyword == null ? "" : keyword.toLowerCase()) + "%";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SEARCH_SQL)) {
            ps.setString(1, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
        return products;
    }

    private Product mapProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setProductId(rs.getInt("product_id"));
        p.setProductName(rs.getString("product_name"));
        p.setDescription(rs.getString("description"));
        p.setCompanyName(rs.getString("company_name"));
        p.setPrice(rs.getDouble("price"));
        p.setStock(rs.getInt("stock"));
        p.setCategory(rs.getString("category"));
        return p;
    }
}
