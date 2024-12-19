package service;

import DAO.Impl.CartDAOImpl;
import DI.Inject;

public class CartService {
    @Inject
    private CartDAOImpl cartDAOImpl;

    public CartDAOImpl getCartDAOImpl() {
        return cartDAOImpl;
    }
}
