package org.example.servlet.categoryController;



import org.example.service.CategoryService;
import org.example.service.DI.DependencyInjector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteCategory")
public class DeleteCategoryServlet extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();
    private final String INDEX="/ReadCategoryServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(categoryService);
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
                categoryService.getCategoryDAOImpl().delete(id);
                    request.setAttribute("message", "Категорию успешно удалена.");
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

