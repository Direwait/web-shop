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

import java.io.Serializable;
import java.sql.Date;
import java.util.List;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "reward_claim")
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class RewardClaim implements Serializable {
    @Id
    @Column(name = "reward_claim_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rewardClaimId;
    @Column(name = "client_id")
    private int clientId;
    @Column(name = "reward_id")
    private int rewardId;
    @Column(name = "reward_claim_date")
    private Date rewardClaimDate;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "reward_id", referencedColumnName = "reward_id", insertable = false, updatable = false)
    private Reward reward;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="client_id", referencedColumnName = "client_id", insertable = false, updatable = false)
    private List<Client> client;
}
