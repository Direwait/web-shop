package org.example.DAO;

import org.example.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDAO {
    Product create(Product product) throws SQLException;

    Product getById(int productId);

    List<Product> getAll();

    Product update(Product product, int productId) throws SQLException;

    Product delete(int productId) throws SQLException;
}