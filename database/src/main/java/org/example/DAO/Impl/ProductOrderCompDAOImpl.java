
package org.example.DAO.Impl;


import org.example.model.ProductOrderComp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductOrderCompDAOImpl extends JpaRepository<ProductOrderComp, Integer> {

}