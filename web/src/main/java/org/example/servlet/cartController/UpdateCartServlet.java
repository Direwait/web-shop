package org.example.servlet.cartController;


import org.example.model.Cart;
import org.example.service.CartService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/UpdateCart")
public class UpdateCartServlet extends HttpServlet {
    private CartService cartService;
    private static final String INDEX="/ReadCartServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.cartService = webContext.getBean(CartService.class);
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
                Cart cartToUpdate = Cart.builder()
                        .clientId(clientIdValue)
                        .build();

                cartService.getCartDAOImpl().update(cartToUpdate,id);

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
