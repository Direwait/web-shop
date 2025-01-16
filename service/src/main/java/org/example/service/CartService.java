package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CartDAOImpl;

@Getter
public class CartService {

    private CartDAOImpl cartDAOImpl;

    public CartService (CartDAOImpl cartDAO) {
        this.cartDAOImpl = cartDAO;
    }
    public CartService() {
    }

    public void getALL(){
        cartDAOImpl.getAll();
    }
}
