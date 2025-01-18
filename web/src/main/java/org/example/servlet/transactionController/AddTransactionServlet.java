package org.example.servlet.transactionController;


import org.example.model.Transaction;
import org.example.service.TransactionService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddTransaction")
public class AddTransactionServlet extends HttpServlet {
    private TransactionService transactionService;
    private static final String INDEX="/ReadTransactionServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.transactionService = webContext.getBean(TransactionService.class);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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
