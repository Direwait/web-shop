package org.example.DAO;

import org.example.model.RewardClaim;

import java.sql.SQLException;
import java.util.List;

public interface RewardClaimDAO {
    RewardClaim create(RewardClaim rewardClaim) throws SQLException;

    RewardClaim getById(int rewardClaimId);

    List<RewardClaim> getAll();

    RewardClaim update(RewardClaim rewardClaim, int rewardClaimId) throws SQLException;

    RewardClaim delete(int rewardClaimId) throws SQLException;
}