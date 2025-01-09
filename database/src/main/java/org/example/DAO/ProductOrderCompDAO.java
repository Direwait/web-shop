
package org.example.DAO;

import org.example.model.ProductOrderComp;

import java.sql.SQLException;
import java.util.List;

public interface ProductOrderCompDAO {
    ProductOrderComp create(ProductOrderComp productOrderComp) throws SQLException;

    ProductOrderComp getByOrderId(int OrderId);

    ProductOrderComp getByClientId(int OrderId);

    List<ProductOrderComp> getAll();


    ProductOrderComp updateByOrder(ProductOrderComp productOrderComp, int orderId) throws SQLException;

    ProductOrderComp updateByProduct(ProductOrderComp productOrderComp, int productId) throws SQLException;

    ProductOrderComp deleteByOrder(int orderId) throws SQLException;

    ProductOrderComp deleteByClient(int clientId) throws SQLException;
}
