package org.example.servlet.productController;


import org.example.service.DI.DependencyInjector;
import org.example.service.ProductService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteProduct")
public class DeleteProductServlet extends HttpServlet {
    private ProductService productService = new ProductService();
    private final String INDEX="/ReadProductServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(productService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String categoryId = request.getParameter("id");

        if (categoryId != null && !categoryId.isEmpty()) {
            try {
                int id = Integer.parseInt(categoryId);
                productService.getProductDAOImpl().delete(id);
                    request.setAttribute("message", "Продукт успешно удален.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            request.setAttribute("error", "ID продукта не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}

