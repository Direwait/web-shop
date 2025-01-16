package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CartItemDAOImpl;

@Getter
public class CartItemService {
    private CartItemDAOImpl cartItemDAOImpl;

    public CartItemService (CartItemDAOImpl cartItemDAO) {
        this.cartItemDAOImpl = cartItemDAO;
    }
    public CartItemService() {
    }

    public void getALL(){
        cartItemDAOImpl.getAll();
    }
}
