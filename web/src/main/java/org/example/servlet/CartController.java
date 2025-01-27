package org.example.servlet;

import org.example.model.Cart;
import org.example.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/cart")
@Controller
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "cart/cart-list";
    }
    private void refreshList(Model model) {
        List<Cart> carts = cartService.getCartDAOImpl().getAll();
        model.addAttribute("listUser", carts);
    }

    @GetMapping("/create")
    public String create(Model model){
        model.addAttribute("cart", new Cart());
        return "cart/create";
    }

    @PostMapping("/create")
    public String createCart(@ModelAttribute("cart") Cart cart, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "cart/create";
        }
        cartService.getCartDAOImpl().create(cart);
        return "redirect:read";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("cart") Cart cart, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "cart/edit";
        }
        cartService.getCartDAOImpl().update(cart,id);
        return "redirect:/cart/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Cart cart = cartService.getCartDAOImpl().getById(id);
        model.addAttribute("cart", cart);
        return "cart/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        cartService.getCartDAOImpl().delete(id);
        return "redirect:/cart/read";
    }
}
