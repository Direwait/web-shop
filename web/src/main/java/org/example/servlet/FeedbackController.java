package org.example.servlet;


import jakarta.validation.Valid;
import org.example.DAO.dto.FeedbackDTO;
import org.example.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/feedbacks")
@RestController
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    @GetMapping
    public List<FeedbackDTO> getAll() {
        return feedbackService.getAll();
    }

    @GetMapping("/{id}")
    public FeedbackDTO getById(@PathVariable Integer id) {
        return feedbackService.getById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public FeedbackDTO createFeedback(@Valid @RequestBody FeedbackDTO cartDTO) {
        return feedbackService.createDto(cartDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public FeedbackDTO updateFeedback(@PathVariable Integer id, @Valid @RequestBody FeedbackDTO feedbackDTO) {
        return feedbackService.updateDto(id, feedbackDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteFeedback(@PathVariable Integer id) {
        feedbackService.deleteById(id);
    }
}
