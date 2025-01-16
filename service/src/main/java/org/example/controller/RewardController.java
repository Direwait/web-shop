package org.example.controller;

import org.example.service.RewardService;

public class RewardController {
    private final RewardService rewardService;

    public void printClientInfo() {
        rewardService.getALL();
    }

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

}
