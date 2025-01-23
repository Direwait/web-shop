package org.example.service;

import lombok.Getter;
import lombok.Setter;
import org.example.DAO.Impl.FeedbackDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Getter
@Service
public class FeedbackService {
    @Autowired
    private FeedbackDAOImpl feedbackDAOImpl;

    public void getALL(){
        feedbackDAOImpl.getAll();
    }
}
