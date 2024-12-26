package org.example.service;

import org.example.DAO.Impl.OrderDAOImpl;
import org.example.service.DI.Inject;

public class OrderService {
    @Inject
    private OrderDAOImpl orderDAOImpl;

    public OrderDAOImpl getOrderDAOImpl() {
        return orderDAOImpl;
    }
}
