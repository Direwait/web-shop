package org.example.servlet.feedbackController;


import org.example.service.DI.DependencyInjector;
import org.example.service.FeedbackService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteFeedback")
public class DeleteFeedbackServlet extends HttpServlet {
    private FeedbackService feedbackService = new FeedbackService();
    private final String INDEX="/ReadFeedbackServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(feedbackService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String feedbackId = request.getParameter("id");

        if (feedbackId != null && !feedbackId.isEmpty()) {
            try {
                int id = Integer.parseInt(feedbackId);
                feedbackService.getFeedbackDAOImpl().delete(id);
                    request.setAttribute("message", "Отзыв успешно удален.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            request.setAttribute("error", "ID продукта не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}