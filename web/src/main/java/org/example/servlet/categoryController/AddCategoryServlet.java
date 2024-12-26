package org.example.servlet.categoryController;



import org.example.model.Category;
import org.example.service.CategoryService;
import org.example.service.DI.DependencyInjector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AddCategory")
public class AddCategoryServlet extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();
    private final String INDEX="/ReadCategoryServlet";


    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(categoryService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id=request.getParameter("id");
        String categoryName = request.getParameter("categoryName");

        try {
            Category newCategory = new Category(1, categoryName);
            categoryService.getCategoryDAOImpl().create(newCategory);
            response.setStatus(HttpServletResponse.SC_OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
