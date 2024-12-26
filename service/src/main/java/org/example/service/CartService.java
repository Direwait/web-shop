package org.example.service;

import org.example.DAO.Impl.CartDAOImpl;
import org.example.service.DI.Inject;

public class CartService {
    @Inject
    private CartDAOImpl cartDAOImpl;

    public CartDAOImpl getCartDAOImpl() {
        return cartDAOImpl;
    }
}
