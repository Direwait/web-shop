package org.example.servlet.feedbackController;


import org.example.model.Feedback;
import org.example.service.FeedbackService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddFeedback")
public class AddFeedbackServlet extends HttpServlet {
    private FeedbackService feedbackService;
    private static final String INDEX="/ReadFeedbackServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.feedbackService = webContext.getBean(FeedbackService.class);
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
            Feedback newFeedback = new Feedback(1,clientIdValue,feedbackComment,feedbackDate,feedbackRating);
            feedbackService.getFeedbackDAOImpl().create(newFeedback);

            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Отзыв успешно добавлен.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
