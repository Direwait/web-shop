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

@WebServlet("/AddProduct")
public class AddProductServlet extends HttpServlet {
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
//        System.out.println("попал в пост");
        String id=request.getParameter("id");
        String categoryId=request.getParameter("categoryId");
        String productName = request.getParameter("productName");
        String productPrice = request.getParameter("productPrice");
        String productImg = request.getParameter("productImg");
        int categoryIdValue = Integer.parseInt(categoryId);
        int productPriceValue = Integer.parseInt(productPrice);
        try {
            Product newProduct = Product.builder()
                    .productId(1)
                    .categoryId(categoryIdValue)
                    .productName(productName)
                    .productPrice(productPriceValue)
                    .productImg(productImg)
                    .build();
            productService.getProductDAOImpl().create(newProduct);

            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Клиент успешно добавлен.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
