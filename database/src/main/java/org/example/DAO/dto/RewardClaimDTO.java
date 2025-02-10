package org.example.DAO.dto;

import jakarta.validation.constraints.NotBlank;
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

    @NotBlank(message = "clientId cannot be empty")
    private int clientId;

    @NotBlank(message = "rewardId cannot be empty")
    private int rewardId;

    @NotBlank(message = "rewardClaimDate cannot be empty")
    private Date rewardClaimDate;

}
