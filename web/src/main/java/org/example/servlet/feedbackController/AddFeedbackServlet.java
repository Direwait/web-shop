package org.example.servlet.feedbackController;


import org.example.model.Feedback;
import org.example.service.DI.DependencyInjector;
import org.example.service.FeedbackService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddFeedback")
public class AddFeedbackServlet extends HttpServlet {
    private final FeedbackService feedbackService = new FeedbackService();
    private final String INDEX="/ReadFeedbackServlet";


    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(feedbackService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String feedbackIdStr = request.getParameter("id");
        String clientIdStr = request.getParameter("clientId"); // Предполагается, что вы получаете clientId
        String feedbackComment = request.getParameter("feedbackComment");
        Date feedbackDate = Date.valueOf(request.getParameter("feedbackDate")); // Формат даты должен быть корректным
        String feedbackRatingStr = request.getParameter("feedbackRating");

        try {
            int id = Integer.parseInt(feedbackIdStr);
            int clientIdValue = Integer.parseInt(clientIdStr);
            int feedbackRating = Integer.parseInt(feedbackIdStr);
            Feedback newFeedback = new Feedback(1,clientIdValue,feedbackComment,feedbackRating,feedbackDate);
            feedbackService.getFeedbackDAOImpl().create(newFeedback);

            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Отзыв успешно добавлен.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
