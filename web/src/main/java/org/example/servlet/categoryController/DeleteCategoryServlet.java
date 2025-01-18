package org.example.servlet.categoryController;

import org.example.service.CategoryService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/DeleteCategory")
public class DeleteCategoryServlet extends HttpServlet {
    private CategoryService categoryService;
    private static final String INDEX="/ReadCategoryServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.categoryService = webContext.getBean(CategoryService.class);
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
            }
        } else {
            request.setAttribute("error", "ID корзины не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
