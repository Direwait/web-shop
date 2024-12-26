package org.example.servlet.transactionController;



import org.example.service.DI.DependencyInjector;
import org.example.service.TransactionService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteTransaction")
public class DeleteTransactionServlet extends HttpServlet {
    private TransactionService transactionService = new TransactionService();
    private final String INDEX="/ReadTransactionServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(transactionService);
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
                transactionService.getTransactionDAOImpl().delete(id);
                    request.setAttribute("message", "Транзакция успешно удален.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            request.setAttribute("error", "ID транзации не указана.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}