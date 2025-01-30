
package org.example.DAO.Impl;

import org.example.model.Reward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RewardDAOImpl extends JpaRepository<Reward, Integer> {

}
