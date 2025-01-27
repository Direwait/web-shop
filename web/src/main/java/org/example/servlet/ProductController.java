package org.example.servlet;

import org.example.model.Client;
import org.example.model.Product;
import org.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/product")
@Controller
public class ProductController {
    @Autowired
    private ProductService productService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "product/product-list";
    }

    private void refreshList(Model model) {
        List<Product> list = productService.getProductDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "product/create";
        }
        productService.getProductDAOImpl().create(product);
        return "product/product-list";
    }

    @GetMapping("/create")
    public String createProduct(Model model){
        model.addAttribute("client", new Product());
        return "product/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "product/edit";
        }
        productService.getProductDAOImpl().update(product,id);
        return "redirect:/product/read";
    }

    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable("id") int id, Model model) {
        Product product = productService.getProductDAOImpl().getById(id);
        model.addAttribute("product", product);
        return "product/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") int id) {
        productService.getProductDAOImpl().delete(id);
        return "redirect:/product/read";
    }
}
