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

@WebServlet("/AddCart")
public class AddCartServlet extends HttpServlet {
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
        String id=request.getParameter("id");
        String clientdId = request.getParameter("clientId");

        try {
            int clientIdValue = Integer.parseInt(clientdId);
            Cart newCart = Cart.builder()
                    .cartId(1)
                    .clientId(clientIdValue)
                    .build();
            cartService.getCartDAOImpl().create(newCart);
            response.setStatus(HttpServletResponse.SC_OK);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
