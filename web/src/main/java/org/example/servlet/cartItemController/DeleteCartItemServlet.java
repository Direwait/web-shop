package org.example.servlet.cartItemController;



import org.example.service.CartItemService;
import org.example.service.DI.DependencyInjector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteCartItem")
public class DeleteCartItemServlet extends HttpServlet {
    private final CartItemService cartItemService = new CartItemService();
    private final String INDEX="/ReadCartItemServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(cartItemService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String cartId = request.getParameter("id");

        if (cartId != null && !cartId.isEmpty()) {
            try {
                int id = Integer.parseInt(cartId);
                cartItemService.getCartItemDAOImpl().delete(id);
                    request.setAttribute("message", "Корзина успешно удалена.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            request.setAttribute("error", "ID корзины не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}