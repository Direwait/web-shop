package org.example.servlet;

import org.example.model.RewardClaim;
import org.example.service.RewardClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/rewardClaim")
@Controller
public class RewardClaimController {
    @Autowired
    private RewardClaimService rewardClaimService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "rewardClaim/rewardClaim-list";
    }
    private void refreshList(Model model) {
        List<RewardClaim> list = rewardClaimService.getRewardClaimDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }
    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("rewardClaim") RewardClaim rewardClaim, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "rewardClaim/create";
        }
        rewardClaimService.getRewardClaimDAOImpl().create(rewardClaim);
        return "redirect:read";
    }

    @GetMapping("/create")
    public String createClient(Model model){
        model.addAttribute("rewardClaim", new RewardClaim());
        return "rewardClaim/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("rewardClaim") RewardClaim rewardClaim, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "rewardClaim/edit";
        }
        rewardClaimService.getRewardClaimDAOImpl().update(rewardClaim,id);
        return "redirect:/rewardClaim/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        RewardClaim rewardClaim = rewardClaimService.getRewardClaimDAOImpl().getById(id);
        model.addAttribute("rewardClaim", rewardClaim);
        return "rewardClaim/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        rewardClaimService.getRewardClaimDAOImpl().delete(id);
        return "redirect:/rewardClaim/read";
    }
}
