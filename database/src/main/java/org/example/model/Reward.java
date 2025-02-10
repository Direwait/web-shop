

package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.io.Serializable;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class Reward implements Serializable {
    @Id
    @Column(name = "reward_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rewardId;

    @Column(name = "reward_description")
    @NotBlank(message = "rewardDescription cannot be empty")
    private String rewardDescription;

    @Column(name = "reward_points_required")
    @Positive(message = "RewardPointsRequired cannot be negative")
    private int RewardPointsRequired;
}
