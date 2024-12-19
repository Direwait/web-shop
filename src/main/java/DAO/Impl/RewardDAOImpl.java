package DAO.Impl;

import DAO.RewardDAO;
import model.Reward;
import util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RewardDAOImpl implements RewardDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM reward WHERE reward_id = ? ;
            """;
    private static final String SELECT_ALL_REWARD = """
            SELECT * from reward ;
            """;
    private static final String INSERT_INTO_REWARD = """
            INSERT INTO reward(
            reward_id,
            reward_description,
            reward_points_required)
            VALUES (?,?,?);
            """;
    private static final String UPDATE_REWARD_BY_ID = """
            UPDATE reward SET
            category_id = ?,
            reward_points_required = ?
            WHERE reward_id = ?;
            """;
    private static final String DELETE_REWARD_BY_ID = """
              DELETE FROM Reward WHERE reward_id = ? ;
            """;
    private static final String REWARD_ID = "reward_id";
    private static final String REWARD_DESCRIPTION = "reward_description";
    private static final String REWARD_POINTS_REQUIRED = "reward_points_required";

    @Override
    public Reward create(Reward reward) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_REWARD)
        ) {
            preparedStatement.setInt(1, reward.getRewardId());
            preparedStatement.setString(2, reward.getRewardDescription());
            preparedStatement.setInt(3, reward.getRewardPointsRequired());
            preparedStatement.executeUpdate();
            connection.commit();
            return reward;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Reward getById(int RewardId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, RewardId);
            Reward Reward = new Reward();
            while (resultSet.next()) {
                Reward.setRewardId(resultSet.getInt(REWARD_ID));
                Reward.setRewardDescription(resultSet.getString(REWARD_DESCRIPTION));
                Reward.setRewardPointsRequired(resultSet.getInt(REWARD_POINTS_REQUIRED));
            }
            return Reward;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Reward> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_REWARD);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Reward> rewards = new ArrayList<>();
            while (resultSet.next()) {
                Reward reward = new Reward();
                reward.setRewardId(resultSet.getInt(REWARD_ID));
                reward.setRewardDescription(resultSet.getString(REWARD_DESCRIPTION));
                reward.setRewardPointsRequired(resultSet.getInt(REWARD_POINTS_REQUIRED));
                rewards.add(reward);
            }
            return rewards;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Reward update(Reward reward, int rewardId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_REWARD_BY_ID)
        ) {
            preparedStatement.setString(1, reward.getRewardDescription());
            preparedStatement.setInt(2, reward.getRewardPointsRequired());
            preparedStatement.setInt(3, rewardId);
            preparedStatement.executeUpdate();
            connection.commit();
            return reward;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Reward delete(int rewardId) throws SQLException {
        Reward reward = this.getById(rewardId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_REWARD_BY_ID)
        ) {
            preparedStatementClient.setInt(1, rewardId);
            preparedStatementClient.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return reward;
    }

    public RewardDAOImpl() {
    }
}
