package com.grocery.model;

import java.io.Serializable;

/**
 * Represents a row in the wishlist table joined with the matching
 * product, so JSPs can render the cart without further lookups.
 */
public class Wishlist implements Serializable {

    private static final long serialVersionUID = 1L;

    private int wishlistId;
    private int userId;
    private int productId;
    private String productName;
    private double price;
    private int quantity;

    public Wishlist() {
    }

    public Wishlist(int wishlistId, int userId, int productId,
                    String productName, double price, int quantity) {
        this.wishlistId = wishlistId;
        this.userId = userId;
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public int getWishlistId() {
        return wishlistId;
    }

    public void setWishlistId(int wishlistId) {
        this.wishlistId = wishlistId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return price * quantity;
    }
}
