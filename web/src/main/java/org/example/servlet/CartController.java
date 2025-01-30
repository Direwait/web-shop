package org.example.servlet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.DAO.dto.CartDTO;
import org.example.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/carts")
@RestController
public class CartController {
    @Autowired
    private CartService cartService;


    @GetMapping
    public List<CartDTO> getAll() {
        return cartService.getAll();
    }

    @GetMapping("/{id}")
    public CartDTO getById(@PathVariable Integer id) {
        return cartService.getById(id);
    }

    @PostMapping
    public CartDTO createCart(@RequestBody CartDTO cartDTO) {
        return cartService.createDto(cartDTO);
    }

    @PutMapping("/{id}")
    public CartDTO updateCart(@PathVariable Integer id, @RequestBody CartDTO cartDTO) {
        return cartService.updateDto(id, cartDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        cartService.deleteById(id);
    }
}
