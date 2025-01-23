package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class ProductService {
    @Autowired
    private ProductDAOImpl productDAOImpl;

    public void getALL(){
        productDAOImpl.getAll();
    }

}
