package org.example.DAO.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data


public class RewardClaimDTO {
    private int rewardClaimId;
    private int clientId;
    private int rewardId;
    private Date rewardClaimDate;

}
