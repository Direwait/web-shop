package org.example.servlet;

import org.example.model.Order;
import org.example.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/order")
@Controller
public class OrderController {
    @Autowired
    private OrderService orderService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "order/order-list"; // Имя JSP без расширения
    }

    private void refreshList(Model model) {
        List<Order> list = orderService.getOrderDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("order") Order order, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "order/create";
        }
        orderService.getOrderDAOImpl().create(order);
        return "redirect:read";
    }

    @GetMapping("/create")
    public String createClient(Model model){
        Order order = new Order();
        model.addAttribute("order", order);
        return "order/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("order") Order order, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "order/edit";
        }
        orderService.getOrderDAOImpl().update(order,id);
        return "redirect:/order/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Order order = orderService.getOrderDAOImpl().getById(id);
        model.addAttribute("order", order);
        return "order/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        orderService.getOrderDAOImpl().delete(id);
        return "redirect:/order/read";
    }
}
