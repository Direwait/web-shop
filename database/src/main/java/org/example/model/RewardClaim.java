//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example.model;

import java.sql.Date;

public class RewardClaim {
    private int rewardClaimId;
    private int clientId;
    private int rewardId;
    private Date rewardClaimDate;

    public RewardClaim() {

    }

    public RewardClaim(int rewardClaimId, int rewardClaimClientId, int rewardClaimRewardId, Date rewardClaimDate) {
        this.rewardClaimId = rewardClaimId;
        this.clientId = rewardClaimClientId;
        this.rewardId = rewardClaimRewardId;
        this.rewardClaimDate = rewardClaimDate;
    }

    public int getClientId() {
        return this.clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getRewardClaimId() {
        return this.rewardClaimId;
    }

    public void setRewardClaimId(int rewardClaimId) {
        this.rewardClaimId = rewardClaimId;
    }

    public int getRewardId() {
        return this.rewardId;
    }

    public void setRewardId(int rewardId) {
        this.rewardId = rewardId;
    }

    public Date getRewardClaimDate() {
        return this.rewardClaimDate;
    }

    public void setRewardClaimDate(Date rewardClaimDate) {
        this.rewardClaimDate = rewardClaimDate;
    }
}
