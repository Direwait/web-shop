package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.FeedbackDAOImpl;


@Getter
public class FeedbackService {

    private FeedbackDAOImpl feedbackDAOImpl;

    public FeedbackService (FeedbackDAOImpl feedbackDAO) {
        this.feedbackDAOImpl = feedbackDAO;
    }
    public FeedbackService() {
    }

    public void getALL(){
        feedbackDAOImpl.getAll();
    }
}
