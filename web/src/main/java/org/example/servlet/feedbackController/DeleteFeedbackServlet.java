package org.example.servlet.feedbackController;


import org.example.service.FeedbackService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/DeleteFeedback")
public class DeleteFeedbackServlet extends HttpServlet {
    private FeedbackService feedbackService;
    private static final String INDEX="/ReadFeedbackServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.feedbackService = webContext.getBean(FeedbackService.class);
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
            }
        } else {
            request.setAttribute("error", "ID продукта не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}