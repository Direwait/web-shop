package org.example.servlet;

import jakarta.validation.Valid;
import org.example.DAO.dto.CartItemDTO;
import org.example.service.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public CartItemDTO createCartItem(@Valid @RequestBody CartItemDTO cartItemDTO) {
        return cartItemService.createDto(cartItemDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public CartItemDTO updateCartItem(@Valid @PathVariable Integer id, @Valid @RequestBody CartItemDTO cartItemDTO) {
        return cartItemService.updateDto(id, cartItemDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteCartItem(@PathVariable Integer id) {
        cartItemService.deleteById(id);
    }
}
