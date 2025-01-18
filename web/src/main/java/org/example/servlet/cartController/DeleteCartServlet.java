package org.example.servlet.cartController;

import org.example.service.CartService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/DeleteCart")
public class DeleteCartServlet extends HttpServlet {
    private CartService cartService;
    private static final String INDEX="/ReadCartServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.cartService = webContext.getBean(CartService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String cartId = request.getParameter("id");

        if (cartId != null && !cartId.isEmpty()) {
            try {
                int id = Integer.parseInt(cartId);
                cartService.getCartDAOImpl().delete(id);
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
