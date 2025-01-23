package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.Order;
import org.example.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/order")
@Controller
public class OrderController {
    @Autowired
    private OrderService orderService;

    @RequestMapping("/readOrder")
    public String displayList(Model model) {
        refreshList(model);
        return "order/order-list"; // Имя JSP без расширения
    }

    private void refreshList(Model model) {
        List<Order> list = orderService.getOrderDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @GetMapping("/readOrder/create")
    public String create(@Valid @ModelAttribute("order") Order order) throws SQLException {
        orderService.getOrderDAOImpl().create(order);
        return "order/order-list";
    }

    @PostMapping
    public String createClient(Model model){
        model.addAttribute("order", new Order());
        return "order/create";
    }

    @PostMapping("/readOrder/edit/{id}")
    public String update(@Valid @ModelAttribute("order") Order order, @PathVariable("id") int id) {
        orderService.getOrderDAOImpl().update(order,id);
        return "order/order-list";
    }

    @GetMapping("/readOrder/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Order order = orderService.getOrderDAOImpl().getById(id);
        model.addAttribute("order", order);
        return "order/edit";
    }

    @PostMapping("readOrder/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        orderService.getOrderDAOImpl().delete(id);
        return "order/order-list";
    }
}
