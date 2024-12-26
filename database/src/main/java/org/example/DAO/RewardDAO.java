package org.example.DAO;

import org.example.model.Reward;

import java.sql.SQLException;
import java.util.List;

public interface RewardDAO {

    Reward create(Reward reward) throws SQLException;

    Reward getById(int rewardId);

    List<Reward> getAll();

    Reward update(Reward reward, int rewardId) throws SQLException;

    Reward delete(int rewardId) throws SQLException;
}