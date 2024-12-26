package org.example.servlet.cartItemController;



import org.example.model.CartItem;
import org.example.service.CartItemService;
import org.example.service.DI.DependencyInjector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AddCartItem")
public class AddCartItemServlet extends HttpServlet {
    private final CartItemService cartItemService = new CartItemService();
    private final String INDEX="/ReadCartItemServlet";

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(cartItemService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id=request.getParameter("id");
        String cartId = request.getParameter("cartId");
        String productId = request.getParameter("productId");
        String quantity = request.getParameter("cartItemQuantity");
        System.out.println(cartId+" "+ productId+" "+ quantity);
        try {
            CartItem cartItem = new CartItem(1, Integer.parseInt(cartId), Integer.parseInt(productId), Integer.parseInt(quantity));
            cartItemService.getCartItemDAOImpl().create(cartItem);
            response.setStatus(HttpServletResponse.SC_OK);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
