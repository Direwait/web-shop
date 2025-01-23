package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.CartItem;
import org.example.model.Client;
import org.example.service.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/cartItem")
@Controller
public class CartItemController {
    @Autowired
    private CartItemService cartItemService;

    @RequestMapping("/readCartItem")
    public String displayList(Model model) {
        refreshList(model);
        return "cart-list"; // Имя JSP без расширения
    }
    private void refreshList(Model model) {
        List<CartItem> list = cartItemService.getCartItemDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @GetMapping("/readCartItem/create")
    public String create(@Valid @ModelAttribute("cartItem") CartItem cartItem) throws SQLException {
        cartItemService.getCartItemDAOImpl().create(cartItem);
        return "clients/cartItem-list";
    }

    @PostMapping("/readCartItem")
    public String createClient(Model model){
        model.addAttribute("cartItem", new CartItem());
        return "cartItem/create";
    }

    @PostMapping("/readCartItem/edit/{id}")
    public String update(@Valid @ModelAttribute("cartItem") CartItem cartItem, @PathVariable("id") int id) {
        cartItemService.getCartItemDAOImpl().update(cartItem,id);
        return "clients/cartItem-list";
    }

    @GetMapping("/readCartItem/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        CartItem cartItem = cartItemService.getCartItemDAOImpl().getById(id);
        model.addAttribute("cartItem", cartItem);
        return "cartItem/edit";
    }
    @PostMapping("readCartItem/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        cartItemService.getCartItemDAOImpl().delete(id);
        return "cartsItem/cartItem-list";
    }
}
