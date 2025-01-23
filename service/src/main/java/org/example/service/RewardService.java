package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.RewardDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class RewardService {
    @Autowired
    private RewardDAOImpl rewardDAOImpl;

    public void getALL(){
        rewardDAOImpl.getAll();
    }

}
