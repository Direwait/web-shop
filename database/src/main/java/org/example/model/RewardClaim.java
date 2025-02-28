//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.validator.constraints.NotEmpty;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table(name = "reward_claim")
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class RewardClaim implements Serializable {
    @Id
    @Column(name = "reward_claim_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rewardClaimId;

    @Column(name = "client_id")
    @NotNull(message = "clientId cannot be empty")
    private int clientId;

    @Column(name = "reward_id")
    @NotNull(message = "rewardId cannot be empty")
    private int rewardId;

    @Column(name = "reward_claim_date")
    @NotNull(message = "rewardClaimDate cannot be empty")
    private Date rewardClaimDate;

    @OneToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name = "reward_id", referencedColumnName = "reward_id", insertable = false, updatable = false)
    private Reward reward;

    @OneToMany(cascade = CascadeType.DETACH)
    @JoinColumn(name="client_id", referencedColumnName = "client_id", insertable = false, updatable = false)
    private List<Client> client;
}
