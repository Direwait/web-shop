package org.example.servlet.transactionController;



import org.example.model.Transaction;
import org.example.service.DI.DependencyInjector;
import org.example.service.TransactionService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddTransaction")
public class AddTransactionServlet extends HttpServlet {
    private final TransactionService transactionService = new TransactionService();
    private final String INDEX="/ReadTransactionServlet";


    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(transactionService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String transactionIdStr = request.getParameter("id");
        String orderIdStr = request.getParameter("orderId");
        String transactionDateStr = request.getParameter("transactionDate"); // Формат даты должен быть корректным
        String transactionAmountStr = request.getParameter("transactionAmount");
        String transactionPointsStr = request.getParameter("transactionPoints");

        try {
            //int transactionId = Integer.parseInt(transactionIdStr);
            int orderId = Integer.parseInt(orderIdStr);
            Date transactionDate = Date.valueOf(transactionDateStr); // Убедитесь, что дата в правильном формате
            int transactionAmount = Integer.parseInt(transactionAmountStr);
            int transactionPoints = Integer.parseInt(transactionPointsStr);

            Transaction newTransaction = Transaction.builder()
                    .transactionId(1)
                    .orderId(orderId)
                    .transactionDate(transactionDate)
                    .transactionAmount(transactionAmount)
                    .transactionPoints(transactionPoints)
                    .build();
            transactionService.getTransactionDAOImpl().create(newTransaction);
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Транзакция успешно добавлена.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
