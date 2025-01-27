package org.example.servlet;

import org.example.model.CartItem;
import org.example.service.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/cartItem")
@Controller
public class CartItemController {
    @Autowired
    private CartItemService cartItemService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "cartItem/cartItem-list"; // Имя JSP без расширения
    }
    private void refreshList(Model model) {
        List<CartItem> list = cartItemService.getCartItemDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("cartItem") CartItem cartItem, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "cartItem/create";
        }
        cartItemService.getCartItemDAOImpl().create(cartItem);
        return "redirect:/cartItem/read";
    }

    @GetMapping("/create")
    public String createClient(Model model){
        model.addAttribute("cartItem", new CartItem());
        return "cartItem/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("cartItem") CartItem cartItem, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "cartItem/edit";
        }
        cartItemService.getCartItemDAOImpl().update(cartItem,id);
        return "redirect:/cartItem/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        CartItem cartItem = cartItemService.getCartItemDAOImpl().getById(id);
        model.addAttribute("cartItem", cartItem);
        return "cartItem/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        cartItemService.getCartItemDAOImpl().delete(id);
        return "redirect:/cartItem/read";
    }
}
