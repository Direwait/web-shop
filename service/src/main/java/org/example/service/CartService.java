package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CartDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class CartService {
    @Autowired
    private CartDAOImpl cartDAOImpl;

    public void getALL(){
        cartDAOImpl.getAll();
    }
}
