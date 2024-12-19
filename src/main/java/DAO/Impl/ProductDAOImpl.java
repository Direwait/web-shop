//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package DAO.Impl;

import DAO.ProductDAO;
import model.Product;
import util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM product WHERE product_id = ? ;
            """;
    private static final String SELECT_ALL_PRODUCT = """
            SELECT * from product ;
            """;
    private static final String INSERT_INTO_PRODUCT = """
            INSERT INTO product(
            product_id,
            category_id,
            product_name,
            product_price,
            product_img)
            VALUES (?,?,?,?,?);
            """;
    private static final String UPDATE_PRODUCT_BY_ID = """
            UPDATE product SET
            category_id = ?,
            product_name = ?,
            product_price = ?,
            product_img = ?
            WHERE cart_id = ?;
            """;
    private static final String DELETE_PRODUCT_BY_ID = """
              DELETE FROM product WHERE product_id = ? ;
            """;
    private static final String PRODUCT_ID = "product_id";
    private static final String CATEGORY_ID = "category_id";
    private static final String PRODUCT_NAME = "product_name";
    private static final String PRODUCT_PRICE = "product_price";
    private static final String PRODUCT_IMG = "product_img";

    @Override
    public Product create(Product product) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_PRODUCT)
        ) {
            preparedStatement.setInt(1, product.getProductId());
            preparedStatement.setInt(2, product.getCategoryId());
            preparedStatement.setString(3, product.getProductName());
            preparedStatement.setInt(4, product.getProductPrice());
            preparedStatement.setString(5, product.getProductImg());
            preparedStatement.executeUpdate();
            connection.commit();
            return product;

        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }

    @Override
    public Product getById(int productId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, productId);
            Product product = new Product();
            while (resultSet.next()) {
                product.setProductId(resultSet.getInt(PRODUCT_ID));
                product.setCategoryId(resultSet.getInt(CATEGORY_ID));
                product.setProductName(resultSet.getString(PRODUCT_NAME));
                product.setProductPrice(resultSet.getInt(PRODUCT_PRICE));
                product.setProductImg(resultSet.getString(PRODUCT_IMG));
            }
            return product;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_PRODUCT);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Product> products = new ArrayList<>();
            while (resultSet.next()) {
                Product product = new Product();
                product.setProductId(resultSet.getInt(PRODUCT_ID));
                product.setCategoryId(resultSet.getInt(CATEGORY_ID));
                product.setProductName(resultSet.getString(PRODUCT_NAME));
                product.setProductPrice(resultSet.getInt(PRODUCT_PRICE));
                product.setProductImg(resultSet.getString(PRODUCT_IMG));
                products.add(product);
            }
            return products;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Product update(Product product, int productId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PRODUCT_BY_ID)
        ) {
            preparedStatement.setInt(1, product.getCategoryId());
            preparedStatement.setString(2, product.getProductName());
            preparedStatement.setInt(3, product.getProductPrice());
            preparedStatement.setString(4, product.getProductImg());
            preparedStatement.setInt(5, productId);
            preparedStatement.executeUpdate();
            connection.commit();
            return product;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Product delete(int productId) throws SQLException {
        Product product = this.getById(productId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_PRODUCT_BY_ID)
        ) {
            preparedStatementClient.setInt(1, productId);
            preparedStatementClient.executeUpdate();
            connection.commit();
            return product;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ProductDAOImpl() {
    }
}
