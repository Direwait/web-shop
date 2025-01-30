package org.example.DAO.Impl;

import org.example.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryDAOImpl extends JpaRepository<Category, Integer> {

}