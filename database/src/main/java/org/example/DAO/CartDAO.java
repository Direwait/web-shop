package org.example.DAO;


import org.example.model.Cart;

import java.sql.SQLException;
import java.util.List;

public interface CartDAO {
    Cart create(Cart cart) throws SQLException;

    Cart getById(int cartId);

    List<Cart> getAll();

    Cart update(Cart cart, int cartId) throws SQLException;

    Cart delete(int cartId) throws SQLException;
}
