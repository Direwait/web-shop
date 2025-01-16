package org.example.servlet.cartItemController;



import org.example.service.CartItemService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/DeleteCartItem")
public class DeleteCartItemServlet extends HttpServlet {
    private CartItemService cartItemService;
    private static final String INDEX="/ReadCartItemServlet";


    @Override
    public void init() throws ServletException{
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        this.cartItemService = context.getBean(CartItemService.class);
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
            }
        } else {
            request.setAttribute("error", "ID корзины не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
