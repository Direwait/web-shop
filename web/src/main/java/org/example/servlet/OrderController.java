package org.example.servlet;

import jakarta.validation.Valid;
import org.example.DAO.dto.OrderDTO;
import org.example.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/orders")
@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public List<OrderDTO> getAll() {
        return orderService.getAll();
    }

    @GetMapping("/{id}")
    public OrderDTO getById(@PathVariable Integer id) {
        return orderService.getById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public OrderDTO createOrder(@Valid @RequestBody OrderDTO cartDTO) {
        return orderService.createDto(cartDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public OrderDTO updateOrder(@PathVariable Integer id, @Valid @RequestBody OrderDTO orderDTO) {
        return orderService.updateDto(id, orderDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Integer id) {
        orderService.deleteById(id);
    }
}
