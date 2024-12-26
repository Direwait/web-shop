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
import java.sql.SQLException;


@WebServlet("/UpdateOrder")
public class UpdateOrderServlet extends HttpServlet {
    private final OrderService orderService = new OrderService();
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
        // Извлечение параметров из запроса
        String cartId = request.getParameter("id");
        String clientId = request.getParameter("clientId");

        if (clientId != null && !clientId.isEmpty()) {
            try {
                int id = Integer.parseInt(cartId);
                int clientIdValue = Integer.parseInt(clientId);
                Order orderToUpdate = new Order(id, clientIdValue);

                try {
                    orderService.getOrderDAOImpl().update(orderToUpdate,id);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                request.setAttribute("message", "Клиент успешно обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID клиента или баллов.");
            }
        } else {
            request.setAttribute("error", "ID клиента не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}

