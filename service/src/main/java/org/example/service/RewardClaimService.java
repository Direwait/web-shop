package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.RewardClaimDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class RewardClaimService {
    @Autowired
    private RewardClaimDAOImpl rewardClaimDAOImpl;

    public void getALL(){
        rewardClaimDAOImpl.getAll();
    }
}
