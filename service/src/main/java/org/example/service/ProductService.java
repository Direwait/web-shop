package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductDAOImpl;

@Getter
public class ProductService {
    private ProductDAOImpl productDAOImpl;

    public ProductService (ProductDAOImpl productDAO) {
        this.productDAOImpl = productDAO;
    }
    public ProductService() {
    }

    public void getALL(){
        productDAOImpl.getAll();
    }

}
