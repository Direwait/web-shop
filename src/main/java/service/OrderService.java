package service;

import DAO.Impl.OrderDAOImpl;
import DI.Inject;

public class OrderService {
    @Inject
    private OrderDAOImpl orderDAOImpl;

    public OrderDAOImpl getOrderDAOImpl() {
        return orderDAOImpl;
    }
}
