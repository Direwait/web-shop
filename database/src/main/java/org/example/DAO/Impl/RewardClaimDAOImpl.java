package org.example.DAO.Impl;

import org.example.DAO.RewardClaimDAO;
import org.example.model.RewardClaim;
import org.example.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RewardClaimDAOImpl implements RewardClaimDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM reward_claim WHERE reward_claim_id = ? ;
            """;
    private static final String SELECT_ALL_REWARDClAIM = """
            SELECT * from reward_claim ;
            """;
    private static final String INSERT_INTO_REWARDClAIM = """
            INSERT INTO reward_claim(
            client_id,
            reward_id,
            reward_claim_date)
            VALUES (?,?,?);
            """;
    private static final String UPDATE_REWARDClAIM_BY_ID = """
            UPDATE reward_claim SET
            client_id = ?,
            reward_id = ?,
            reward_claim_date = ?
            WHERE reward_claim_id = ?;
            """;
    private static final String DELETE_REWARDClAIM_BY_ID = """
              DELETE FROM reward_claim WHERE reward_claim_id = ? ;
            """;
    private static final String REWARD_CLAIM_ID = "reward_claim_id";
    private static final String CLIENT_ID = "client_id";
    private static final String REWARD_ID = "reward_id";
    private static final String REWARD_CLAIM_DATE = "reward_claim_date";

    @Override
    public RewardClaim create(RewardClaim rewardClaim) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_REWARDClAIM)
        ) {
            preparedStatement.setInt(1, rewardClaim.getClientId());
            preparedStatement.setInt(2, rewardClaim.getRewardId());
            preparedStatement.setDate(3, rewardClaim.getRewardClaimDate());
            preparedStatement.executeUpdate();
            return rewardClaim;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public RewardClaim getById(int RewardClaimId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID)
        ) {
            preparedStatement.setInt(1, RewardClaimId);
            ResultSet resultSet = preparedStatement.executeQuery();
            RewardClaim rewardClaim = new RewardClaim();
            while (resultSet.next()) {
                rewardClaim.setRewardClaimId(resultSet.getInt(REWARD_CLAIM_ID));
                rewardClaim.setClientId(resultSet.getInt(CLIENT_ID));
                rewardClaim.setRewardId(resultSet.getInt(REWARD_ID));
                rewardClaim.setRewardClaimDate(resultSet.getDate(REWARD_CLAIM_DATE));
            }
            return rewardClaim;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<RewardClaim> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_REWARDClAIM);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<RewardClaim> rewardClaims = new ArrayList<>();
            while (resultSet.next()) {
                RewardClaim rewardClaim = new RewardClaim();
                rewardClaim.setRewardClaimId(resultSet.getInt(REWARD_CLAIM_ID));
                rewardClaim.setClientId(resultSet.getInt(CLIENT_ID));
                rewardClaim.setRewardId(resultSet.getInt(REWARD_ID));
                rewardClaim.setRewardClaimDate(resultSet.getDate(REWARD_CLAIM_DATE));
                rewardClaims.add(rewardClaim);
            }
            return rewardClaims;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public RewardClaim update(RewardClaim rewardClaim, int rewardClaimId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_REWARDClAIM_BY_ID)
        ) {
            preparedStatement.setInt(1, rewardClaim.getClientId());
            preparedStatement.setInt(2, rewardClaim.getRewardId());
            preparedStatement.setDate(3, rewardClaim.getRewardClaimDate());
            preparedStatement.setInt(4, rewardClaimId);

            preparedStatement.executeUpdate();
            return rewardClaim;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public RewardClaim delete(int rewardClaimId) throws SQLException {
        RewardClaim rewardClaim = this.getById(rewardClaimId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_REWARDClAIM_BY_ID)
        ) {
            preparedStatementClient.setInt(1, rewardClaimId);
            preparedStatementClient.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rewardClaim;
    }

    public RewardClaimDAOImpl() {
    }
}