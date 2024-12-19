package DAO.Impl;
import DAO.CartItemDAO;
import model.CartItem;
import util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartItemDAOImpl implements CartItemDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM cart_item WHERE cart_item_id = ? ;
            """;
    private static final String SELECT_ALL_CARTITEM = """
            SELECT * from cart_item ;
            """;
    private static final String INSERT_INTO_CARTITEM = """
            INSERT INTO cart_item(
            cart_item_id,
            cart_id,
            product_id,
            cart_item_quantity)
            VALUES (?,?,?,?);
            """;
    private static final String UPDATE_CARTITEM_BY_ID = """
            UPDATE cart_item SET
            cart_id = ?,
            product_id = ?,
            cart_item_quantity = ?
            WHERE cart_item_id = ?;
            """;
    private static final String DELETE_CARTITEM_BY_ID = """
            DELETE FROM cart_item WHERE cart_item_id = ? ;
            """;


    private static final String CART_ITEM_ID = "cart_item_id";
    private static final String CART_ID = "cart_id";
    private static final String PRODUCT_ID = "product_id";
    private static final String CART_ITEM_QUANTITY = "cart_item_quantity";


    @Override
    public CartItem create(CartItem cartItem) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_CARTITEM)
        ) {
            preparedStatement.setInt(1, cartItem.getCartItemId());
            preparedStatement.setInt(2, cartItem.getCartId());
            preparedStatement.setInt(3, cartItem.getProductId());
            preparedStatement.setInt(4, cartItem.getCartItemQuantity());
            connection.commit();
            return cartItem;
        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }

    @Override
    public CartItem getById(int cartItemId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, cartItemId);
            CartItem cartItem = new CartItem();
            while (resultSet.next()) {
                cartItem.setCartId(resultSet.getInt(CART_ITEM_ID));
                cartItem.setCartId(resultSet.getInt(CART_ID));
                cartItem.setProductId(resultSet.getInt(PRODUCT_ID));
                cartItem.setCartItemQuantity(resultSet.getInt(CART_ITEM_QUANTITY));
            }
            return cartItem;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CartItem> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_CARTITEM);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<CartItem> cartItems = new ArrayList<>();
            while (resultSet.next()) {
                CartItem cartItem = new CartItem();
                cartItem.setCartId(resultSet.getInt(CART_ITEM_ID));
                cartItem.setCartId(resultSet.getInt(CART_ID));
                cartItem.setProductId(resultSet.getInt(PRODUCT_ID));
                cartItem.setCartItemQuantity(resultSet.getInt(CART_ITEM_QUANTITY));
                cartItems.add(cartItem);
            }
            return cartItems;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public CartItem update(CartItem cartItem, int cartItemId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_CARTITEM_BY_ID)
        ) {
            preparedStatement.setInt(1, cartItem.getCartId());
            preparedStatement.setInt(2, cartItem.getProductId());
            preparedStatement.setInt(3, cartItem.getCartItemQuantity());
            preparedStatement.setInt(4, cartItemId);

            preparedStatement.executeUpdate();
            connection.commit();
            return cartItem;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public CartItem delete(int clientItemId) throws SQLException {
        CartItem cartItem = this.getById(clientItemId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementCartItem = connection.prepareStatement(DELETE_CARTITEM_BY_ID)
        ) {
            preparedStatementCartItem.setInt(1, clientItemId);
            preparedStatementCartItem.executeUpdate();
            connection.commit();
            return cartItem;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public CartItemDAOImpl() {
    }
}