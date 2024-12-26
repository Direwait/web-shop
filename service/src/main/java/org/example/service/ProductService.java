package org.example.service;

import org.example.DAO.Impl.ProductDAOImpl;
import org.example.service.DI.Inject;

public class ProductService {
    @Inject
    private ProductDAOImpl productDAOImpl;

    public ProductDAOImpl getProductDAOImpl() {
        return productDAOImpl;
    }
}
