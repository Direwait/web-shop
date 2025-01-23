package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.RewardClaim;
import org.example.service.RewardClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/rewardClaim")
@Controller
public class RewardClaimController {
    @Autowired
    private RewardClaimService rewardClaimService;

    @RequestMapping("/readRewardClaim")
    public String displayList(Model model) {
        refreshList(model);
        return "rewardClaim/rewardClaim-list"; // Имя JSP без расширения
    }
    private void refreshList(Model model) {
        List<RewardClaim> list = rewardClaimService.getRewardClaimDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }
    @GetMapping("/readRewardClaim/create")
    public String create(@Valid @ModelAttribute("rewardClaim") RewardClaim rewardClaim) throws SQLException {
        rewardClaimService.getRewardClaimDAOImpl().create(rewardClaim);
        return "rewardClaim/rewardClaim-list";
    }
    @PostMapping
    public String createClient(Model model){
        model.addAttribute("rewardClaim", new RewardClaim());
        return "rewardClaim/create";
    }

    @PostMapping("/readRewardClaim/edit/{id}")
    public String update(@Valid @ModelAttribute("rewardClaim") RewardClaim rewardClaim, @PathVariable("id") int id) {
        rewardClaimService.getRewardClaimDAOImpl().update(rewardClaim,id);
        return "rewardClaim/rewardClaim-list";
    }

    @GetMapping("/readRewardClaim/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        RewardClaim rewardClaim = rewardClaimService.getRewardClaimDAOImpl().getById(id);
        model.addAttribute("rewardClaim", rewardClaim);
        return "rewardClaim/edit";
    }
    @PostMapping("readRewardClaim/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        rewardClaimService.getRewardClaimDAOImpl().delete(id);
        return "rewardClaim/reward-list";
    }
}
