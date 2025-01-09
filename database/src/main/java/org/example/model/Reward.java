//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Reward implements Serializable {
    @Id
    @Column(name = "reward_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rewardId;
    @Column(name = "reward_description")
    private String rewardDescription;
    @Column(name = "reward_points_required")
    private int RewardPointsRequired;
}
