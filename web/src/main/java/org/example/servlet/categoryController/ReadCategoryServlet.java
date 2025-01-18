package org.example.servlet.categoryController;


import org.example.model.Category;
import org.example.service.CategoryService;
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

@WebServlet("/ReadCategoryServlet")
public class ReadCategoryServlet extends HttpServlet {
    private CategoryService categoryService;
    private static final String INDEX = "/WEB-INF/view/category-list.jsp";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.categoryService = webContext.getBean(CategoryService.class);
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
        List<Category> carts = categoryService.getCategoryDAOImpl().getAll();
        request.setAttribute("listUser", carts);
    }
}
