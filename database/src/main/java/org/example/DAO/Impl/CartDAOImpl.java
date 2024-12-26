package org.example.DAO.Impl;

import org.example.DAO.CartDAO;
import org.example.model.Cart;
import org.example.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartDAOImpl implements CartDAO {
    private static final String SELECT_BY_ID = """ 
            SELECT * FROM cart WHERE cart_id = ? ;
            """;
    private static final String SELECT_ALL_CART = """
            SELECT * from cart ;
            """;
    private static final String INSERT_INTO_CART = """
            INSERT INTO cart(
            client_id)
            VALUES (?);
            """;
    private static final String UPDATE_CART_BY_ID = """
            UPDATE cart SET
            client_id = ?
            WHERE cart_id = ?;
            """;
    private static final String DELETE_CART_BY_ID = """
              DELETE FROM cart WHERE cart_id = ? ;
            """;
    private static final String CART_ID = "cart_id";
    private static final String CLIENT_ID = "client_id";

    @Override
    public Cart create(Cart cart) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_CART)
        ) {
            preparedStatement.setInt(1, cart.getClientId());
            preparedStatement.executeUpdate();
            return cart;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Cart getById(int cartId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);

        ) {
            preparedStatement.setInt(1, cartId);
            ResultSet resultSet = preparedStatement.executeQuery();
            Cart client = new Cart();
            while (resultSet.next()) {
                client.setCartId(resultSet.getInt(CART_ID));
                client.setClientId(resultSet.getInt(CLIENT_ID));
            }
            return client;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Cart> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_CART);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Cart> carts = new ArrayList<>();
            while (resultSet.next()) {
                Cart cart = new Cart();
                cart.setCartId(resultSet.getInt(CART_ID));
                cart.setClientId(resultSet.getInt(CLIENT_ID));
                carts.add(cart);
            }
            return carts;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Cart update(Cart cart, int cartId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_CART_BY_ID)
        ) {
            connection.setAutoCommit(false);
            preparedStatement.setInt(1, cart.getClientId());
            preparedStatement.setInt(2, cartId);
            preparedStatement.executeUpdate();
            connection.commit();
            return cart;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Cart delete(int cartId) throws SQLException {
        Cart cart = this.getById(cartId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_CART_BY_ID)
        ) {
            connection.setAutoCommit(false);
            preparedStatementClient.setInt(1, cartId);
            preparedStatementClient.executeUpdate();
            connection.commit();
            return cart;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public CartDAOImpl() {
    }
}