package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.RewardClaimDAOImpl;

@Getter
public class RewardClaimService {
    private RewardClaimDAOImpl rewardClaimDAOImpl;

    public RewardClaimService (RewardClaimDAOImpl rewardClaimDAO) {
        this.rewardClaimDAOImpl = rewardClaimDAO;
    }
    public RewardClaimService() {
    }

    public void getALL(){
        rewardClaimDAOImpl.getAll();
    }
}
