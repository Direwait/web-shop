
package org.example.DAO.Impl;

import org.example.model.Cart;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartDAOImpl extends JpaRepository<Cart, Integer> {

}