package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CartItemDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class CartItemService {
    @Autowired
    private CartItemDAOImpl cartItemDAOImpl;

    public void getALL(){
        cartItemDAOImpl.getAll();
    }
}
