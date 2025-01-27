package org.example.servlet;

import org.example.model.Reward;
import org.example.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/reward")
@Controller
public class RewardController {
    @Autowired
    private RewardService rewardService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "reward/reward-list";
    }
    private void refreshList(Model model) {
        List<Reward> list = rewardService.getRewardDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("reward") Reward reward, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "reward/create";
        }
        rewardService.getRewardDAOImpl().create(reward);
        return "redirect:read";
    }

    @GetMapping("/create")
    public String createClient(Model model){
        model.addAttribute("reward", new Reward());
        return "reward/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("cart") Reward reward, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "reward/edit";
        }
        rewardService.getRewardDAOImpl().update(reward,id);
        return "redirect:/reward/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Reward reward = rewardService.getRewardDAOImpl().getById(id);
        model.addAttribute("reward", reward);
        return "reward/edit";
    }
    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        rewardService.getRewardDAOImpl().delete(id);
        return "redirect:/reward/read";
    }
}
