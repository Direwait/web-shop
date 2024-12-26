package org.example.DAO.Impl;

import org.example.DAO.ProductOrderCompDAO;
import org.example.model.ProductOrderComp;
import org.example.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductOrderCompDAOImpl implements ProductOrderCompDAO {
    private static final String SELECT_BY_ORDER_ID = """
            SELECT * FROM product_order_comp WHERE order_id = ? ;
            """;
    private static final String SELECT_BY_PRODUCT_ID = """
            SELECT * FROM product_order_comp WHERE product_id = ? ;
            """;
    private static final String SELECT_ALL_PRODUCTORDERCOMP = """
            SELECT * from product_order_comp ;
            """;
    private static final String INSERT_INTO_PRODUCTORDERCOMP = """
            INSERT INTO product_order_comp(
            product_id,
            order_id,
            quantity)
            VALUES (?,?,?);
            """;
    private static final String UPDATE_PRODUCTORDERCOMP_BY_ORDER_ID = """
            UPDATE product_order_comp SET
            product_id = ?,
            quantity = ?
            WHERE order_id = ?;
            """;
    private static final String UPDATE_PRODUCTORDERCOMP_BY_PRODUCT_ID = """
            UPDATE product_order_comp SET
            order_id = ?,
            quantity = ?
            WHERE product_id = ?;
            """;
    private static final String DELETE_PRODUCTORDERCOMP_BY_ORDER_ID = """
            DELETE FROM product_order_comp WHERE order_id = ? ;
            """;
    private static final String DELETE_PRODUCTORDERCOMP_BY_PRODUCT_ID = """
            DELETE FROM product_order_comp WHERE product_id = ? ;
            """;
    private static final String PRODUCT_ID = "product_id";
    private static final String ORDER_ID = "order_id";
    private static final String QUANTITY = "quantity";

    @Override
    public Boolean create(ProductOrderComp productOrderComp) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_PRODUCTORDERCOMP)
        ) {
            preparedStatement.setInt(1, productOrderComp.getProductId());
            preparedStatement.setInt(2, productOrderComp.getOrderId());
            preparedStatement.setInt(3, productOrderComp.getQuantity());

            int rowsAffected = preparedStatement.executeUpdate();
            connection.commit();
            return rowsAffected > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public ProductOrderComp getByOrderId(int OrderId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ORDER_ID)
        ) {
            preparedStatement.setInt(1, OrderId);
            ResultSet resultSet = preparedStatement.executeQuery();
            ProductOrderComp productOrderComp = new ProductOrderComp();
            while (resultSet.next()) {
                productOrderComp.setProductId(resultSet.getInt(PRODUCT_ID));
                productOrderComp.setOrderId(resultSet.getInt(ORDER_ID));
                productOrderComp.setQuantity(resultSet.getInt(QUANTITY));
            }
            return productOrderComp;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp getByClientId(int clientId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_PRODUCT_ID);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, clientId);
            ProductOrderComp productOrderComp = new ProductOrderComp();
            while (resultSet.next()) {
                productOrderComp.setProductId(resultSet.getInt(PRODUCT_ID));
                productOrderComp.setOrderId(resultSet.getInt(ORDER_ID));
                productOrderComp.setQuantity(resultSet.getInt(QUANTITY));
            }
            return productOrderComp;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductOrderComp> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_PRODUCTORDERCOMP);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<ProductOrderComp> productOrderComps = new ArrayList<>();
            while (resultSet.next()) {
                ProductOrderComp productOrderComp = new ProductOrderComp();
                productOrderComp.setProductId(resultSet.getInt(PRODUCT_ID));
                productOrderComp.setOrderId(resultSet.getInt(ORDER_ID));
                productOrderComp.setOrderId(resultSet.getInt(QUANTITY));
                productOrderComps.add(productOrderComp);
            }
            return productOrderComps;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp updateByOrder(ProductOrderComp productOrderComp, int orderId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PRODUCTORDERCOMP_BY_ORDER_ID)
        ) {
            preparedStatement.setInt(1, productOrderComp.getProductId());
            preparedStatement.setInt(2, productOrderComp.getQuantity());
            preparedStatement.setInt(3, orderId);
            preparedStatement.executeUpdate();
            connection.commit();
            return productOrderComp;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp updateByProduct(ProductOrderComp productOrderComp, int productId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PRODUCTORDERCOMP_BY_PRODUCT_ID)
        ) {
            preparedStatement.setInt(1, productOrderComp.getOrderId());
            preparedStatement.setInt(2, productOrderComp.getQuantity());
            preparedStatement.setInt(3, productId);
            preparedStatement.executeUpdate();
            connection.commit();
            return productOrderComp;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp deleteByOrder(int orderId) throws SQLException {
        ProductOrderComp productOrderComp = this.getByOrderId(orderId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_PRODUCTORDERCOMP_BY_ORDER_ID)
        ) {
            preparedStatementClient.setInt(1, orderId);
            preparedStatementClient.executeUpdate();
            connection.commit();
            return productOrderComp;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp deleteByClient(int clientId) throws SQLException {
        ProductOrderComp productOrderComp = this.getByOrderId(clientId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_PRODUCTORDERCOMP_BY_PRODUCT_ID)
        ) {
            preparedStatementClient.setInt(1, clientId);
            preparedStatementClient.executeUpdate();
            connection.commit();
            return productOrderComp;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ProductOrderCompDAOImpl() {
    }
}