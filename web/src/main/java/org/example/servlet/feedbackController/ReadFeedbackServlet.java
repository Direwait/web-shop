package org.example.servlet.feedbackController;


import org.example.model.Feedback;
import org.example.service.FeedbackService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ReadFeedbackServlet")
public class ReadFeedbackServlet extends HttpServlet {
    private FeedbackService feedbackService;
    private static final String INDEX = "/WEB-INF/view/feedback-list.jsp";

    @Override
    public void init() throws ServletException {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        this.feedbackService = context.getBean(FeedbackService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        displayList(request, response);
    }

    private void displayList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        refreshList(request);
        RequestDispatcher dispatcher = request.getRequestDispatcher(INDEX);
        dispatcher.forward(request, response);
    }

    private void refreshList(HttpServletRequest request) {
        List<Feedback> feedbacks = feedbackService.getFeedbackDAOImpl().getAll();
        request.setAttribute("listUser", feedbacks);
    }
}