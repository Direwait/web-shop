package DAO.Impl;

import DAO.OrderDAO;
import model.Order;
import util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM orders WHERE order_id = ? ;
            """;
    private static final String SELECT_FROM_ORDERS = """
            SELECT * from orders ;
            """;
    private static final String INSERT_INTO_ORDERS = """
            INSERT INTO orders(
            order_id,
            client_id)
            VALUES (?,?);
            """;
    private static final String UPDATE_ORDERS_BY_ID = """
            UPDATE orders SET
            client_id = ?
            WHERE order_id = ?;
            """;
    private static final String DELETE_ORDERS_BY_ID = """
              DELETE FROM orders WHERE order_id = ? ;
            """;
    private static final String ORDER_ID = "order_id";
    private static final String CLIENT_ID = "client_id";

    @Override
    public Order create(Order order) throws SQLException {
        try (Connection connection = ConnectionManager.open(); PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_ORDERS)) {
            preparedStatement.setInt(1, order.getOrderId());
            preparedStatement.setInt(2, order.getClientId());
            preparedStatement.executeUpdate();
            connection.commit();
            return order;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Order getById(int orderId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID)
        ) {
            preparedStatement.setInt(1, orderId);
            ResultSet resultSet = preparedStatement.executeQuery();
            Order order = new Order();
            while (resultSet.next()) {
                order.setOrderId(resultSet.getInt(ORDER_ID));
                order.setClientId(resultSet.getInt(CLIENT_ID));
            }
            return order;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Order> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_FROM_ORDERS);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Order> orders = new ArrayList<>();
            while (resultSet.next()) {
                Order order = new Order();
                order.setOrderId(resultSet.getInt(ORDER_ID));
                order.setClientId(resultSet.getInt(CLIENT_ID));
                orders.add(order);
            }
            return orders;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Order update(Order order, int orderId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ORDERS_BY_ID)
        ) {
            preparedStatement.setInt(1, order.getClientId());
            preparedStatement.setInt(2, orderId);
            preparedStatement.executeUpdate();
            connection.commit();
            return order;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Order delete(int orderId) throws SQLException {
        Order order = this.getById(orderId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_ORDERS_BY_ID)
        ) {
            preparedStatementClient.setInt(1, orderId);
            preparedStatementClient.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return order;
    }

    public OrderDAOImpl() {
    }
}