package org.example.DAO;

import org.example.model.Feedback;

import java.sql.SQLException;
import java.util.List;

public interface FeedbackDAO {
    Feedback create(Feedback feedback) throws SQLException;

    Feedback getById(int feedbackId);

    List<Feedback> getAll();

    Feedback update(Feedback feedback, int feedbackId) throws SQLException;

    Feedback delete(int feedbackId) throws SQLException;
}