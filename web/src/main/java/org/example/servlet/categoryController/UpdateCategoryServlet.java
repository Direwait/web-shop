package org.example.servlet.categoryController;



import org.example.model.Category;
import org.example.service.CategoryService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/UpdateCategory")
public class UpdateCategoryServlet extends HttpServlet {
    private CategoryService categoryService;
    private static final String INDEX="/ReadCategoryServlet";


    @Override
    public void init() throws ServletException {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        this.categoryService = context.getBean(CategoryService.class);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Извлечение параметров из запроса
        String categoryId = request.getParameter("id");
        String categoryName = request.getParameter("categoryName");

        if (categoryName != null && !categoryName.isEmpty()) {
            try {
                int id = Integer.parseInt(categoryId);
                Category categoryToUpdate = new Category(id, categoryName);

                categoryService.getCategoryDAOImpl().update(categoryToUpdate,id);

                request.setAttribute("message", "Клиент успешно обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID клиента или баллов.");
            }
        } else {
            request.setAttribute("error", "ID клиента не указан.");
        }

        // Перенаправление на страницу с сообщением об успехе или ошибке
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
