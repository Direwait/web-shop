package org.example.servlet;

import jakarta.validation.Valid;
import org.example.DAO.dto.RewardDTO;
import org.example.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/rewards")
@RestController
public class RewardController {
    @Autowired
    private RewardService rewardService;

    @GetMapping
    public List<RewardDTO> getAll() {
        return rewardService.getAll();
    }

    @GetMapping("/{id}")
    public RewardDTO getById(@PathVariable Integer id) {
        return rewardService.getById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public RewardDTO createReward(@Valid @RequestBody RewardDTO rewardDTO) {
        return rewardService.createDto(rewardDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public RewardDTO updateReward(@PathVariable Integer id, @Valid @RequestBody RewardDTO rewardDTO) {
        return rewardService.updateDto(id, rewardDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteReward(@PathVariable Integer id) {
        rewardService.deleteById(id);
    }
}
