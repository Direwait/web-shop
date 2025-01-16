package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductOrderCompDAOImpl;

@Getter
public class ProductOrderCompService {
    private ProductOrderCompDAOImpl productOrderCompDAOImpl;

    public ProductOrderCompService (ProductOrderCompDAOImpl productOrderCompDAO) {
        this.productOrderCompDAOImpl = productOrderCompDAO;
    }
    public ProductOrderCompService() {
    }

    public void getALL(){
        productOrderCompDAOImpl.getAll();
    }

}
