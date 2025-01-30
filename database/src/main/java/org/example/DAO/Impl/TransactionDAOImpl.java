
package org.example.DAO.Impl;

import org.example.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.sql.SQLException;

import java.util.List;

@Repository
public interface TransactionDAOImpl extends JpaRepository<Transaction, Integer> {

}