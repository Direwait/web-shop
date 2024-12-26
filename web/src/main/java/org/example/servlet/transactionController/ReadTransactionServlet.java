package org.example.servlet.transactionController;



import org.example.model.Transaction;
import org.example.service.DI.DependencyInjector;
import org.example.service.TransactionService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ReadTransactionServlet")
public class ReadTransactionServlet extends HttpServlet {
    private final TransactionService transactionService = new TransactionService();
    private static final String INDEX = "/WEB-INF/view/transaction-list.jsp";

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(transactionService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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
        List<Transaction> transactions = transactionService.getTransactionDAOImpl().getAll();
        request.setAttribute("listUser", transactions);
    }
}