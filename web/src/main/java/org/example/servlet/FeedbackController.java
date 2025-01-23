package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.Client;
import org.example.model.Feedback;
import org.example.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/feedback")
@Controller
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    @RequestMapping("/readFeedback")
    public String displayList(Model model) {
        refreshList(model);
        return "feedback/feedback-list"; // Имя JSP без расширения
    }
    private void refreshList(Model model) {
        List<Feedback> list = feedbackService.getFeedbackDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }
    @GetMapping("/readFeedback/create")
    public String create(@Valid @ModelAttribute("feedback") Feedback feedback) throws SQLException {
        feedbackService.getFeedbackDAOImpl().create(feedback);
        return "feedbacks/feedback-list";
    }
    @PostMapping
    public String createClient(Model model){
        model.addAttribute("feedback", new Feedback());
        return "feedback/create";
    }

    @PostMapping("/readFeedback/edit/{id}")
    public String update(@Valid @ModelAttribute("feedback") Feedback feedback, @PathVariable("id") int id) {
        feedbackService.getFeedbackDAOImpl().update(feedback,id);
        return "feedback/feedback-list";
    }

    @GetMapping("/readFeedback/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Feedback feedback = feedbackService.getFeedbackDAOImpl().getById(id);
        model.addAttribute("feedback", feedback);
        return "feedback/edit";
    }
    @PostMapping("readFeedback/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        feedbackService.getFeedbackDAOImpl().delete(id);
        return "feedback/feedback-list";
    }
}
