package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.CartItem;
import org.example.model.Category;
import org.example.model.Client;
import org.example.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/category")
@Controller
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @RequestMapping("/readCategory")
    public String displayList(Model model) {
        refreshList(model);
        return "category/category-list"; // Имя JSP без расширения
    }

    private void refreshList(Model model) {
        List<Category> list = categoryService.getCategoryDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @GetMapping("/readCategory/create")
    public String create(@Valid @ModelAttribute("category") Category category) throws SQLException {
        categoryService.getCategoryDAOImpl().create(category);
        return "category/category-list";
    }

    @PostMapping
    public String createClient(Model model){
        model.addAttribute("client", new Client());
        return "category/create";
    }

    @PostMapping("/readCategory/edit/{id}")
    public String update(@Valid @ModelAttribute("cart") Category category, @PathVariable("id") int id) {
        categoryService.getCategoryDAOImpl().update(category,id);
        return "category/category-list";
    }

    @GetMapping("/readCategory/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Category category = categoryService.getCategoryDAOImpl().getById(id);
        model.addAttribute("category", category);
        return "category/edit";
    }
    @PostMapping("readCart/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        categoryService.getCategoryDAOImpl().delete(id);
        return "category/category-list";
    }
}
