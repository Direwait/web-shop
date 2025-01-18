package org.example.servlet.orderController;


import org.example.model.Order;
import org.example.service.OrderService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/UpdateOrder")
public class UpdateOrderServlet extends HttpServlet {
    private OrderService orderService;
    private static final String INDEX="/ReadOrderServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.orderService = webContext.getBean(OrderService.class);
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
                Order orderToUpdate = Order.builder()
                        .orderId(id)
                        .clientId(clientIdValue)
                        .build();

                orderService.getOrderDAOImpl().update(orderToUpdate,id);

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

