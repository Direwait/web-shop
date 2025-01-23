package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.Client;
import org.example.model.Product;
import org.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/product")
@Controller
public class ProductController {
    @Autowired
    private ProductService productService;

    @RequestMapping("/readProduct")
    public String displayList(Model model) {
        refreshList(model);
        return "product/product-list"; // Имя JSP без расширения
    }
    private void refreshList(Model model) {
        List<Product> list = productService.getProductDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }
    @GetMapping("/readClient/create")
    public String create(@Valid @ModelAttribute("product") Product product) throws SQLException {
        productService.getProductDAOImpl().create(product);
        return "product/product-list";
    }
    @PostMapping
    public String createProduct(Model model){
        model.addAttribute("client", new Client());
        return "product/create";
    }

    @PostMapping("/readProduct/edit/{id}")
    public String update(@Valid @ModelAttribute("product") Product product, @PathVariable("id") int id) {
        productService.getProductDAOImpl().update(product,id);
        return "product/product-list";
    }

    @GetMapping("/readProduct/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Product product = productService.getProductDAOImpl().getById(id);
        model.addAttribute("product", product);
        return "product/edit";
    }

    @PostMapping("readProduct/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        productService.getProductDAOImpl().delete(id);
        return "product/product-list";
    }
}
