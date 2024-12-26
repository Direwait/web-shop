package org.example.DAO;

import org.example.model.Category;

import java.sql.SQLException;
import java.util.List;

public interface CategoryDAO {
    Category create(Category cart) throws SQLException;

    Category getById(int cartId);

    List<Category> getAll();

    Category update(Category cart, int cartId) throws SQLException;

    Category delete(int cartId) throws SQLException;
}