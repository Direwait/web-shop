package org.example.DAO;

import org.example.model.Order;

import java.sql.SQLException;
import java.util.List;

public interface OrderDAO {
    Order create(Order product) throws SQLException;

    Order getById(int orderId);

    List<Order> getAll();

    Order update(Order order, int orderId) throws SQLException;

    Order delete(int orderId) throws SQLException;
}