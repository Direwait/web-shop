package org.example.service;

import org.example.DAO.Impl.RewardDAOImpl;
import org.example.service.DI.Inject;

public class RewardService {
    @Inject
    private RewardDAOImpl rewardDAOImpl;

    public RewardDAOImpl getRewardDAOImpl() {
        return rewardDAOImpl;
    }
}
