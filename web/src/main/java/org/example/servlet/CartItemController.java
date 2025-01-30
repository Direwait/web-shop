package org.example.servlet;

import org.example.DAO.dto.CartItemDTO;
import org.example.service.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/cartItems")
@RestController
public class CartItemController {
    @Autowired
    private CartItemService cartItemService;

    @GetMapping
    public List<CartItemDTO> getAll() {
        return cartItemService.getAll();
    }

    @GetMapping("/{id}")
    public CartItemDTO getById(@PathVariable Integer id) {
        return cartItemService.getById(id);
    }

    @PostMapping
    public CartItemDTO createCart(@RequestBody CartItemDTO cartItemDTO) {
        return cartItemService.createDto(cartItemDTO);
    }

    @PutMapping("/{id}")
    public CartItemDTO updateCart(@PathVariable Integer id, @RequestBody CartItemDTO cartItemDTO) {
        return cartItemService.updateDto(id, cartItemDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        cartItemService.deleteById(id);
    }
}
