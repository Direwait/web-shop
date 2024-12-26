package org.example.servlet.productController;



import org.example.model.Product;
import org.example.service.DI.DependencyInjector;
import org.example.service.ProductService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ReadProductServlet")
public class ReadProductServlet extends HttpServlet {
    private final ProductService productService = new ProductService();
    private static final String INDEX = "/WEB-INF/view/product-list.jsp";

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(productService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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
        List<Product> products = productService.getProductDAOImpl().getAll();
        request.setAttribute("listUser", products);
    }
}