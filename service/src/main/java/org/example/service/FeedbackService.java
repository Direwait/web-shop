package org.example.service;

import org.example.DAO.Impl.FeedbackDAOImpl;
import org.example.service.DI.Inject;

public class FeedbackService {
    @Inject
    private FeedbackDAOImpl feedbackDAOImpl;

    public FeedbackDAOImpl getFeedbackDAOImpl() {
        return feedbackDAOImpl;
    }
}
