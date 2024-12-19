package service;

import DAO.Impl.CartItemDAOImpl;
import DI.Inject;


public class CartItemService {
    @Inject
    private CartItemDAOImpl cartItemDAOImpl;

    public CartItemDAOImpl getCartItemDAOImpl() {
        return cartItemDAOImpl;
    }
}
