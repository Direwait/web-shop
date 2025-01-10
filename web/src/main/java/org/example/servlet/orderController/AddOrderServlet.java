package org.example.servlet.orderController;

import org.example.model.Order;
import org.example.service.DI.DependencyInjector;
import org.example.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AddOrder")
public class AddOrderServlet extends HttpServlet {
    private OrderService orderService = new OrderService();
    private final String INDEX="/ReadOrderServlet";


    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(orderService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        System.out.println("попал в пост");
        String id=request.getParameter("id");
        String clientdId = request.getParameter("clientId");

        try {
            int clientIdValue = Integer.parseInt(clientdId);
            Order newOrder = Order.builder()
                    .orderId(1)
                    .clientId(clientIdValue)
                    .build();
            orderService.getOrderDAOImpl().create(newOrder);

            response.setStatus(HttpServletResponse.SC_OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
