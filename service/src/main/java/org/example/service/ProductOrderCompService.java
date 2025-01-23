package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductOrderCompDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class ProductOrderCompService {
    @Autowired
    private ProductOrderCompDAOImpl productOrderCompDAOImpl;

    public void getALL(){
        productOrderCompDAOImpl.getAll();
    }

}
