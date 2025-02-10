package org.example.DAO.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class RewardDTO {
    private int rewardId;

    @NotBlank(message = "rewardDescription cannot be empty")
    private String rewardDescription;

    @Positive(message = "RewardPointsRequired cannot be negative")
    private int RewardPointsRequired;
}
