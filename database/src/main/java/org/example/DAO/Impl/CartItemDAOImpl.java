package org.example.DAO.Impl;
import org.example.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemDAOImpl extends JpaRepository<CartItem, Integer> {

}