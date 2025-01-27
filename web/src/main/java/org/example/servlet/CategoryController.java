package org.example.servlet;


import org.example.model.Category;
import org.example.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/category")
@Controller
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "category/category-list";
    }

    private void refreshList(Model model) {
        List<Category> list = categoryService.getCategoryDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("category") Category category, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "category/create";
        }
        categoryService.getCategoryDAOImpl().create(category);
        return "redirect:read";
    }

    @GetMapping("/create")
    public String createClient(Model model){
        model.addAttribute("category", new Category());
        return "category/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("category") Category category, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "category/edit";
        }
        categoryService.getCategoryDAOImpl().update(category,id);
        return "redirect:/category/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Category category = categoryService.getCategoryDAOImpl().getById(id);
        model.addAttribute("category", category);
        return "category/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        categoryService.getCategoryDAOImpl().delete(id);
        return "redirect:/category/read";
    }
}
