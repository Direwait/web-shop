package org.example.DAO.Impl;

import org.example.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackDAOImpl extends JpaRepository<Feedback, Integer> {

}