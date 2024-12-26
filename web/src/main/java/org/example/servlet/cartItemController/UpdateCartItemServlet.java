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
import java.sql.SQLException;


@WebServlet("/UpdateCartItem")
public class UpdateCartItemServlet extends HttpServlet {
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

        System.out.println(quantity);
        if (cartId != null && !cartId.isEmpty()) {
            try {
                CartItem newCartItem = new CartItem(1, Integer.parseInt(cartId), Integer.parseInt(productId), Integer.parseInt(quantity));
                try {
                    cartItemService.getCartItemDAOImpl().update(newCartItem,Integer.parseInt(id));
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                request.setAttribute("message", "Продукт в корзину успешно обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID cart item или баллов.");
            }
        } else {
            request.setAttribute("error", "ID cart item не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}

