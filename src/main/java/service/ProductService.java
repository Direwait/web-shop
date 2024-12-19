package service;

import DAO.Impl.ProductDAOImpl;
import DI.Inject;

public class ProductService {
    @Inject
    private ProductDAOImpl productDAOImpl;

    public ProductDAOImpl getProductDAOImpl() {
        return productDAOImpl;
    }
}
