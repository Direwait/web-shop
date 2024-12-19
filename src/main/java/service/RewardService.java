package service;

import DAO.Impl.RewardDAOImpl;
import DI.Inject;

public class RewardService {
    @Inject
    private RewardDAOImpl rewardDAOImpl;

    public RewardDAOImpl getRewardDAOImpl() {
        return rewardDAOImpl;
    }
}
