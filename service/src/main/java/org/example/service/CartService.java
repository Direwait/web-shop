package org.example.service;

import jakarta.transaction.Transactional;
import lombok.Getter;
import org.example.DAO.Impl.CartDAOImpl;
import org.example.model.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Getter
@Service
public class CartService {
    @Autowired
    private CartDAOImpl cartDAOImpl;

    public List<Cart> getAll(){
       return cartDAOImpl.getAll();
    }
}
