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
import java.sql.SQLException;


@WebServlet("/UpdateFeedback")
public class UpdateFeedbackServlet extends HttpServlet {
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
        String clientIdStr = request.getParameter("clientId");
        String feedbackComment = request.getParameter("feedbackComment");
        String feedbackRatingStr = request.getParameter("feedbackRating");
        Date feedbackDate = Date.valueOf(request.getParameter("feedbackDate"));

        if (feedbackComment != null && !feedbackComment.isEmpty()) {
            try {
                int id = Integer.parseInt(feedbackIdStr);
                int clientIdValue = Integer.parseInt(clientIdStr);
                int feedbackRating = Integer.parseInt(feedbackRatingStr);
                Feedback feedbackToUpdate = new Feedback(1,clientIdValue,feedbackComment,feedbackRating,feedbackDate);
                try {
                    feedbackService.getFeedbackDAOImpl().update(feedbackToUpdate,id);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                request.setAttribute("message", "Отзыв успешно обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID отзыва.");
            }
        } else {
            request.setAttribute("error", "ID продукта не указан.");
        }

        response.sendRedirect(request.getContextPath() + INDEX);
    }
}