package org.example.servlet.cartController;



import org.example.model.Cart;
import org.example.service.CartService;
import org.example.service.DI.DependencyInjector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;


@WebServlet("/UpdateCart")
public class UpdateCartServlet extends HttpServlet {
    private final CartService cartService = new CartService();
    private final String INDEX="/ReadCartServlet";


    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(cartService);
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
                Cart cartToUpdate = new Cart(id, clientIdValue);

                try {
                    cartService.getCartDAOImpl().update(cartToUpdate,id);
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

