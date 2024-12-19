//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package model;

public class RewardClaim {
    private int rewardClaimId;
    private int clientId;
    private int rewardId;
    private String rewardClaimDate;

    public RewardClaim() {

    }

    public RewardClaim(int rewardClaimId, int rewardClaimClientId, int rewardClaimRewardId, String rewardClaimDate) {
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

    public String getRewardClaimDate() {
        return this.rewardClaimDate;
    }

    public void setRewardClaimDate(String rewardClaimDate) {
        this.rewardClaimDate = rewardClaimDate;
    }
}
