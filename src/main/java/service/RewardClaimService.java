package service;

import DAO.Impl.RewardClaimDAOImpl;
import DI.Inject;

public class RewardClaimService {
    @Inject
    private RewardClaimDAOImpl rewardClaimDAOImpl;

    public RewardClaimDAOImpl getRewardClaimDAOImpl() {
        return rewardClaimDAOImpl;
    }
}
