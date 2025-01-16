package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.OrderDAOImpl;

@Getter
public class OrderService {
    private OrderDAOImpl orderDAOImpl;

    public OrderService (OrderDAOImpl orderDAO) {
        this.orderDAOImpl = orderDAO;
    }
    public OrderService() {
    }

    public void getALL(){
        orderDAOImpl.getAll();
    }
}
