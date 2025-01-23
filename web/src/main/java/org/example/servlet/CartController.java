package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.Cart;
import org.example.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/carts")
@Controller
public class CartController {
    @Autowired
    private CartService cartService;

    @RequestMapping("/readCart")
    public String displayList(Model model) {
        refreshList(model);
        return "cart/cart-list"; // Имя JSP без расширения
    }

    private void refreshList(Model model) {
        List<Cart> carts = cartService.getCartDAOImpl().getAll();
        model.addAttribute("listUser", carts);
    }

    @GetMapping("/readCart/create")
    public String create(@Valid @ModelAttribute("cart") Cart cart) throws SQLException {
        cartService.getCartDAOImpl().create(cart);
        return "cart/cart-list";
    }
    @PostMapping
    public String createCart(Model model){
        model.addAttribute("cart", new Cart());
        return "cart/create";
    }

    @PostMapping("/readCart/edit/{id}")
    public String update(@Valid @ModelAttribute("cart") Cart cart, @PathVariable("id") int id) {
        cartService.getCartDAOImpl().update(cart,id);
        return "cart/cart-list";
    }

    @GetMapping("/readCart/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Cart cart = cartService.getCartDAOImpl().getById(id);
        model.addAttribute("cart", cart);
        return "cart/edit";
    }
    @PostMapping("readCart/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        cartService.getCartDAOImpl().delete(id);
        return "cart/cart-list";
    }
}
