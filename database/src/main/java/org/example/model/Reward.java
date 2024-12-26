//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example.model;

public class Reward {
    private int rewardId;
    private String rewardDescription;
    private int RewardPointsRequired;

    public Reward() {
    }

    public Reward(int rewardId, String rewardDescription, int RewardPointsRequired) {
        this.rewardId = rewardId;
        this.rewardDescription = rewardDescription;
        this.RewardPointsRequired = RewardPointsRequired;
    }

    public int getRewardId() {
        return rewardId;
    }

    public void setRewardId(int rewardId) {
        this.rewardId = rewardId;
    }

    public String getRewardDescription() {
        return rewardDescription;
    }

    public void setRewardDescription(String rewardDescription) {
        this.rewardDescription = rewardDescription;
    }

    public int getRewardPointsRequired() {
        return RewardPointsRequired;
    }

    public void setRewardPointsRequired(int RewardPointsRequired) {
        this.RewardPointsRequired = RewardPointsRequired;
    }

    @Override
    public String toString() {
        return "Reward{" +
                "rewardId=" + rewardId +
                ", rewardDescription='" + rewardDescription + '\'' +
                ", RewardPointsRequired=" + RewardPointsRequired +
                '}';
    }
}
