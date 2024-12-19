package DAO.Impl;

import DAO.CategoryDAO;
import model.Category;
import util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAOImpl implements CategoryDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM category WHERE category_id = ? ;
            """;
    private static final String SELECT_ALL_CATEGORY = """
            SELECT * from category ;
            """;
    private static final String INSERT_INTO_CATEGORY = """
            INSERT INTO category(
            category_id,
            name)
            VALUES (?,?);
            """;
    private static final String UPDATE_CATEGORY_BY_ID = """
            UPDATE category SET
            name = ?
            WHERE category_id = ?
            """;
    private static final String DELETE_CART_BY_ID = """
              DELETE FROM category WHERE category_id = ? ;
            """;
    private static final String CATEGORY_ID = "category_id";
    private static final String NAME = "name";

    @Override
    public Category create(Category category) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_CATEGORY)
        ) {
            preparedStatement.setInt(1, category.getCategoryId());
            preparedStatement.setString(2, category.getName());
            preparedStatement.executeUpdate();
            connection.commit();
            return category;
        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }

    @Override
    public Category getById(int categoryId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, categoryId);
            Category category = new Category();
            while (resultSet.next()) {
                category.setCategoryId(resultSet.getInt(CATEGORY_ID));
                category.setName(resultSet.getString(NAME));
            }
            return category;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Category> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_CATEGORY);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Category> categories = new ArrayList<>();
            while (resultSet.next()) {
                Category category = new Category();
                category.setCategoryId(resultSet.getInt(CATEGORY_ID));
                category.setName(resultSet.getString(NAME));
                categories.add(category);
            }
            return categories;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Category update(Category category, int categoryId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_CATEGORY_BY_ID)
        ) {
            preparedStatement.setString(1, category.getName());
            preparedStatement.setInt(2, categoryId);
            preparedStatement.executeUpdate();
            connection.commit();
            return category;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Category delete(int categoryId) throws SQLException {
        Category category = this.getById(categoryId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_CART_BY_ID)
        ) {
            preparedStatementClient.setInt(1, categoryId);
            preparedStatementClient.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return category;
    }

    public CategoryDAOImpl() {
    }
}