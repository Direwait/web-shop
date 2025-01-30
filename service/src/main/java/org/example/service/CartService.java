package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CartDAOImpl;
import org.example.DAO.dto.CartDTO;
import org.example.DAO.dto.CartItemDTO;
import org.example.model.Cart;
import org.example.model.CartItem;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Getter
@Service
public class CartService {
    @Autowired
    private CartDAOImpl cartDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private CartDTO convertEntityToDto(Cart entity){
        CartDTO objectDTO = CartDTO.builder().build();
        objectDTO = modelMapper.map(entity, CartDTO.class);
        return objectDTO;
    }
    private Cart convertDtoToEntity(CartDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        Cart entity = Cart.builder().build();
        entity = modelMapper.map(objectDTO, Cart.class);
        return entity;
    }


    public CartDTO getById(Integer id) {
        Cart cart = cartDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(cart);
    }
    public List<CartDTO> getAll() {
        List<Cart> carts = cartDAOImpl.findAll();
        return carts.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        cartDAOImpl.deleteById(id);
    }
    public CartDTO createDto(CartDTO cartDTO) {
        Cart cart = convertDtoToEntity(cartDTO);
        Cart savedCart = cartDAOImpl.save(cart);
        return convertEntityToDto(savedCart);
    }
    public CartDTO updateDto(Integer id, CartDTO cartDTO) {
        cartDAOImpl.findById(id).orElseThrow();
        Cart existingCart = convertDtoToEntity(cartDTO);
        existingCart.setCartId(id);
        Cart updatedCart = cartDAOImpl.save(existingCart);
        return convertEntityToDto(updatedCart);
    }
}
