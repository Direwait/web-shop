package org.example.controller;

import org.example.service.FeedbackService;

public class FeedbackController {
    private final FeedbackService feedbackService;

    public void printClientInfo() {
        feedbackService.getALL();
    }

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

}
