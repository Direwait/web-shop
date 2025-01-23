package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.Client;
import org.example.model.Reward;
import org.example.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/claim")
@Controller
public class RewardController {
    @Autowired
    private RewardService rewardService;

    @RequestMapping("/readReward")
    public String displayList(Model model) {
        refreshList(model);
        return "reward/reward-list"; // Имя JSP без расширения
    }
    private void refreshList(Model model) {
        List<Reward> list = rewardService.getRewardDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }
    @GetMapping("/readReward/create")
    public String create(@Valid @ModelAttribute("reward") Reward reward) throws SQLException {
        rewardService.getRewardDAOImpl().create(reward);
        return "reward/reward-list";
    }
    @PostMapping
    public String createClient(Model model){
        model.addAttribute("client", new Client());
        return "reward/create";
    }

    @PostMapping("/readReward/edit/{id}")
    public String update(@Valid @ModelAttribute("cart") Reward reward, @PathVariable("id") int id) {
        rewardService.getRewardDAOImpl().update(reward,id);
        return "reward/reward-list";
    }

    @GetMapping("/readReward/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Reward reward =  rewardService.getRewardDAOImpl().getById(id);
        model.addAttribute("reward", reward);
        return "reward/edit";
    }
    @PostMapping("readReward/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        rewardService.getRewardDAOImpl().delete(id);
        return "reward/reward-list";
    }
}
