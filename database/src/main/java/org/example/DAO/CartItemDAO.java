package org.example.DAO;

import org.example.model.CartItem;

import java.sql.SQLException;
import java.util.List;

public interface CartItemDAO {
    CartItem create(CartItem cartItem) throws SQLException;

    CartItem getById(int cartItemId);

    List<CartItem> getAll();

    CartItem update(CartItem cartItem, int cartItemId) throws SQLException;

    CartItem delete(int cartItemId) throws SQLException;
}