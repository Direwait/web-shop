package service;

import DAO.Impl.ProductOrderCompDAOImpl;
import DI.Inject;

public class ProductOrderCompService {
    @Inject
    private ProductOrderCompDAOImpl productOrderCompDAOImpl;

    public ProductOrderCompDAOImpl getProductOrderCompDAOImpl() {
        return productOrderCompDAOImpl;
    }
}
