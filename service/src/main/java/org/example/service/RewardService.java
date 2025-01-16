package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.RewardDAOImpl;

@Getter
public class RewardService {
    private RewardDAOImpl rewardDAOImpl;

    public RewardService (RewardDAOImpl rewardDAO) {
        this.rewardDAOImpl = rewardDAO;
    }
    public RewardService() {
    }

    public void getALL(){
        rewardDAOImpl.getAll();
    }

}
