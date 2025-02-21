package org.example.servlet;

import jakarta.validation.Valid;
import org.example.DAO.dto.RewardClaimDTO;
import org.example.service.RewardClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public RewardClaimDTO createRewardClaim(@Valid @RequestBody RewardClaimDTO rewardClaimDTO) {
        return rewardClaimService.createDto(rewardClaimDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public RewardClaimDTO updateRewardClaim(@PathVariable Integer id, @Valid @RequestBody RewardClaimDTO rewardClaimDTO) {
        return rewardClaimService.updateDto(id, rewardClaimDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteRewardClaim(@PathVariable Integer id) {
        rewardClaimService.deleteById(id);
    }
}
