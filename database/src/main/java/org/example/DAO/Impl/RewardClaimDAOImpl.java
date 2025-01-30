
package org.example.DAO.Impl;

import org.example.model.RewardClaim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RewardClaimDAOImpl extends JpaRepository<RewardClaim, Integer> {

}