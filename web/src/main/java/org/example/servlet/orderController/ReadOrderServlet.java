package org.example.servlet.orderController;


import org.example.model.Order;
import org.example.service.DI.DependencyInjector;
import org.example.service.OrderService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ReadOrderServlet")
public class ReadOrderServlet extends HttpServlet {
    private final OrderService cartService = new OrderService();
    private static final String INDEX = "/WEB-INF/view/order-list.jsp";

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(cartService);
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
        List<Order> orders = cartService.getOrderDAOImpl().getAll();
        request.setAttribute("listUser", orders);
    }
}