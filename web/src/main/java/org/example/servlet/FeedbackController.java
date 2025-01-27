package org.example.servlet;


import org.example.model.Feedback;
import org.example.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/feedback")
@Controller
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "feedback/feedback-list";
    }

    private void refreshList(Model model) {
        List<Feedback> list = feedbackService.getFeedbackDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("feedback") Feedback feedback, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "feedback/create";
        }
        feedbackService.getFeedbackDAOImpl().create(feedback);
        return "redirect:read";
    }

    @GetMapping("/create")
    public String createClient(Model model){
        Feedback feedback = new Feedback();
        model.addAttribute("feedback", feedback);
        return "feedback/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("feedback") Feedback feedback, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "feedback/edit";
        }
        feedbackService.getFeedbackDAOImpl().update(feedback,id);
        return "redirect:/feedback/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Feedback feedback = feedbackService.getFeedbackDAOImpl().getById(id);
        model.addAttribute("feedback", feedback);
        return "feedback/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        feedbackService.getFeedbackDAOImpl().delete(id);
        return "redirect:/feedback/read";
    }
}
