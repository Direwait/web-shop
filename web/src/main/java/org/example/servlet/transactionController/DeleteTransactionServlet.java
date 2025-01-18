package org.example.servlet.transactionController;

import org.example.service.TransactionService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/DeleteTransaction")
public class DeleteTransactionServlet extends HttpServlet {
    private TransactionService transactionService;
    private static final String INDEX="/ReadTransactionServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.transactionService = webContext.getBean(TransactionService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String feedbackId = request.getParameter("id");

        if (feedbackId != null && !feedbackId.isEmpty()) {
            try {
                int id = Integer.parseInt(feedbackId);
                transactionService.getTransactionDAOImpl().delete(id);
                    request.setAttribute("message", "Транзакция успешно удален.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID.");
            }
        } else {
            request.setAttribute("error", "ID транзации не указана.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}