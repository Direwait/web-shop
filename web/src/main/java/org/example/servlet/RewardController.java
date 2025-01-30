package org.example.servlet;

import org.example.DAO.dto.RewardDTO;
import org.example.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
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

    @PostMapping
    public RewardDTO createReward(@RequestBody RewardDTO rewardDTO) {
        return rewardService.createDto(rewardDTO);
    }

    @PutMapping("/{id}")
    public RewardDTO updateReward(@PathVariable Integer id, @RequestBody RewardDTO rewardDTO) {
        return rewardService.updateDto(id, rewardDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteReward(@PathVariable Integer id) {
        rewardService.deleteById(id);
    }
}
