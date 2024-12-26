package org.example.service;

import org.example.DAO.Impl.RewardClaimDAOImpl;
import org.example.service.DI.Inject;

public class RewardClaimService {
    @Inject
    private RewardClaimDAOImpl rewardClaimDAOImpl;

    public RewardClaimDAOImpl getRewardClaimDAOImpl() {
        return rewardClaimDAOImpl;
    }
}
