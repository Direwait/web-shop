package org.example.servlet.cartItemController;


import lombok.Setter;
import org.example.model.CartItem;
import org.example.service.CartItemService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Setter
@WebServlet("/ReadCartItemServlet")
public class ReadCartItemServlet extends HttpServlet {
    private CartItemService cartItemService;
    private static final String INDEX = "/WEB-INF/view/cartitem-list.jsp";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.cartItemService = webContext.getBean(CartItemService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        displayList(request, response);
    }

    private void displayList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        refreshList(request);
        RequestDispatcher dispatcher = request.getRequestDispatcher(INDEX);
        dispatcher.forward(request, response);
    }

    private void refreshList(HttpServletRequest request) {
        List<CartItem> carts = cartItemService.getCartItemDAOImpl().getAll();
        request.setAttribute("listUser", carts);
    }
}
