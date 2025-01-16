package org.example.servlet.cartController;


import org.example.model.Cart;
import org.example.service.CartService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AddCart")
public class AddCartServlet extends HttpServlet {
    private CartService cartService;
    private static final String INDEX="/ReadCartServlet";

    @Override
    public void init() throws ServletException {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        this.cartService = context.getBean(CartService.class);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String clientId = request.getParameter("clientId");

        try {
            int clientIdValue = Integer.parseInt(clientId);
            Cart newCart = Cart.builder()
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
