package org.example.service;

import org.example.DAO.Impl.ProductOrderCompDAOImpl;
import org.example.service.DI.Inject;

public class ProductOrderCompService {
    @Inject
    private ProductOrderCompDAOImpl productOrderCompDAOImpl;

    public ProductOrderCompDAOImpl getProductOrderCompDAOImpl() {
        return productOrderCompDAOImpl;
    }
}
