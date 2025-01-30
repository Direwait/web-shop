package org.example.servlet;

import org.example.DAO.dto.RewardClaimDTO;
import org.example.service.RewardClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/rewardClaims")
@RestController
public class RewardClaimController {
    @Autowired
    private RewardClaimService rewardClaimService;

    @GetMapping
    public List<RewardClaimDTO> getAll() {
        return rewardClaimService.getAll();
    }

    @GetMapping("/{id}")
    public RewardClaimDTO getById(@PathVariable Integer id) {
        return rewardClaimService.getById(id);
    }

    @PostMapping
    public RewardClaimDTO createRewardClaim(@RequestBody RewardClaimDTO cartDTO) {
        return rewardClaimService.createDto(cartDTO);
    }

    @PutMapping("/{id}")
    public RewardClaimDTO updateRewardClaim(@PathVariable Integer id, @RequestBody RewardClaimDTO rewardClaimDTO) {
        return rewardClaimService.updateDto(id, rewardClaimDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteRewardClaim(@PathVariable Integer id) {
        rewardClaimService.deleteById(id);
    }
}
