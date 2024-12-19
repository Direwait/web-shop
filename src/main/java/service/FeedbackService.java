package service;

import DAO.Impl.FeedbackDAOImpl;
import DI.Inject;

public class FeedbackService {
    @Inject
    private FeedbackDAOImpl feedbackDAOImpl;

    public FeedbackDAOImpl getFeedbackDAOImpl() {
        return feedbackDAOImpl;
    }
}
