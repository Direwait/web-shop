package org.example.service;

import lombok.Getter;
import lombok.Setter;
import org.example.DAO.Impl.OrderDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class OrderService {
    @Autowired
    private OrderDAOImpl orderDAOImpl;

    public void getALL(){
        orderDAOImpl.getAll();
    }
}
