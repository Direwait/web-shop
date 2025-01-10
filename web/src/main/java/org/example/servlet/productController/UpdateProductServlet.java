package org.example.servlet.productController;



import org.example.model.Product;
import org.example.service.DI.DependencyInjector;
import org.example.service.ProductService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;


@WebServlet("/UpdateProduct")
public class UpdateProductServlet extends HttpServlet {
    private final ProductService productService = new ProductService();
    private final String INDEX="/ReadProductServlet";

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(productService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String productId = request.getParameter("id");
        String productName = request.getParameter("productName");
        String categoryId = request.getParameter("categoryId");
        String productPrice = request.getParameter("productPrice");
        String productImg = request.getParameter("productImg");
        int id = Integer.parseInt(productId);
        int categoryIdValue = Integer.parseInt(categoryId);
        int productPriceValue = Integer.parseInt(productPrice);
        if (productName != null && !productName.isEmpty()) {
            try {
                Product productToUpdate = Product.builder()
                        .productId(id)
                        .productId(categoryIdValue)
                        .productName(productName)
                        .productPrice(productPriceValue)
                        .productImg(productImg)
                        .build();
                productService.getProductDAOImpl().update(productToUpdate,id);

                request.setAttribute("message", "Продукт успешно обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID продукта.");
            }
        } else {
            request.setAttribute("error", "ID продукта не указан.");
        }

        response.sendRedirect(request.getContextPath() + INDEX);
    }
}

