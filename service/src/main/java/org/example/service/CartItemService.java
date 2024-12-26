package org.example.service;

import org.example.DAO.Impl.CartItemDAOImpl;
import org.example.service.DI.Inject;

public class CartItemService {
    @Inject
    private CartItemDAOImpl cartItemDAOImpl;

    public CartItemDAOImpl getCartItemDAOImpl() {
        return cartItemDAOImpl;
    }
}
