//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package DAO.Impl;

import DAO.FeedbackDAO;
import model.Feedback;
import util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAOImpl implements FeedbackDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM feedback WHERE feedback_id = ? ;
            """;
    private static final String SELECT_ALL_FEEDBACK = """
            SELECT * from feedback ;
            """;
    private static final String INSERT_INTO_FEEDBACK = """
            INSERT INTO feedback(
            feedback_id,
            feedback_description,
            feedback_points_required)
            VALUES (?,?,?);
            """;
    private static final String UPDATE_FEEDBACK_BY_ID = """
            UPDATE Feedback SET
            category_id = ?,
            feedback_points_required = ?
            WHERE Feedback_id = ?;
            """;
    private static final String DELETE_FEEDBACK_BY_ID = """
              DELETE FROM feedback WHERE feedback_id = ? ;
            """;
    private static final String FEEDBACK_ID = "feedback_id";
    private static final String CLIENT_ID = "client_id";
    private static final String FEEDBACK_COMMENT = "feedback_comment";
    private static final String FEEDBACK_RATING = "feedback_rating";
    private static final String FEEDBACK_DATE = "feedback_date";

    @Override
    public Feedback create(Feedback feedback) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_FEEDBACK)
        ) {
            preparedStatement.setInt(1, feedback.getFeedbackId());
            preparedStatement.setInt(2, feedback.getClientId());
            preparedStatement.setString(3, feedback.getFeedbackComment());
            preparedStatement.setInt(4, feedback.getFeedbackRating());
            preparedStatement.setString(5, feedback.getFeedbackDate());
            connection.commit();
            return feedback;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Feedback getById(int FeedbackId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, FeedbackId);
            Feedback feedback = new Feedback();
            while (resultSet.next()) {
                feedback.setFeedbackId(resultSet.getInt(FEEDBACK_ID));
                feedback.setClientId(resultSet.getInt(CLIENT_ID));
                feedback.setFeedbackComment(resultSet.getString(FEEDBACK_COMMENT));
                feedback.setFeedbackRating(resultSet.getInt(FEEDBACK_RATING));
                feedback.setFeedbackDate(resultSet.getString(FEEDBACK_DATE));
            }
            return feedback;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Feedback> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_FEEDBACK);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Feedback> feedbacks = new ArrayList<>();
            while (resultSet.next()) {
                Feedback feedback = new Feedback();
                feedback.setFeedbackId(resultSet.getInt(FEEDBACK_ID));
                feedback.setClientId(resultSet.getInt(CLIENT_ID));
                feedback.setFeedbackComment(resultSet.getString(FEEDBACK_COMMENT));
                feedback.setFeedbackRating(resultSet.getInt(FEEDBACK_RATING));
                feedback.setFeedbackDate(resultSet.getString(FEEDBACK_DATE));
                feedbacks.add(feedback);
            }
            return feedbacks;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Feedback update(Feedback feedback, int feedbackId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_FEEDBACK_BY_ID)
        ) {
            preparedStatement.setInt(1, feedback.getClientId());
            preparedStatement.setString(2, feedback.getFeedbackComment());
            preparedStatement.setInt(3, feedback.getFeedbackRating());
            preparedStatement.setString(4, feedback.getFeedbackDate());
            preparedStatement.setInt(5, feedbackId);
            preparedStatement.executeUpdate();
            connection.commit();
            return feedback;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Feedback delete(int feedbackId) throws SQLException {
        Feedback feedback = this.getById(feedbackId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementFeedback = connection.prepareStatement(DELETE_FEEDBACK_BY_ID)
        ) {
            preparedStatementFeedback.setInt(1, feedbackId);
            preparedStatementFeedback.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return feedback;
    }

    public FeedbackDAOImpl() {
    }
}