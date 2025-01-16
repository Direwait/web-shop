package org.example.controller;

import org.example.service.RewardClaimService;

public class RewardClaimController {
    private final RewardClaimService rewardClaimService;

    public void printClientInfo() {
        rewardClaimService.getALL();
    }

    public RewardClaimController(RewardClaimService rewardClaimService) {
        this.rewardClaimService = rewardClaimService;
    }

}
