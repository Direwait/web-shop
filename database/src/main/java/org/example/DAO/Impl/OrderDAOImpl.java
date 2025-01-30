package org.example.DAO.Impl;


import org.example.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderDAOImpl extends JpaRepository<Order, Integer> {

}