package org.example.servlet;


import org.example.DAO.dto.CategoryDTO;
import org.example.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/categories")
@RestController
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public List<CategoryDTO> getAll() {
        return categoryService.getAll();
    }

    @GetMapping("/{id}")
    public CategoryDTO getById(@PathVariable Integer id) {
        return categoryService.getById(id);
    }

    @PostMapping
    public CategoryDTO createCart(@RequestBody CategoryDTO categoryDTO) {
        return categoryService.createDto(categoryDTO);
    }

    @PutMapping("/{id}")
    public CategoryDTO updateCart(@PathVariable Integer id, @RequestBody CategoryDTO categoryDTO) {
        return categoryService.updateDto(id, categoryDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        categoryService.deleteById(id);
    }
}
