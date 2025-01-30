package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CartItemDAOImpl;
import org.example.DAO.dto.CartDTO;
import org.example.DAO.dto.CartItemDTO;
import org.example.model.Cart;
import org.example.model.CartItem;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class CartItemService {
    @Autowired
    private CartItemDAOImpl cartItemDAOImpl;

    @Autowired
    private ModelMapper modelMapper;

    private CartItemDTO convertEntityToDto(CartItem entity) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        CartItemDTO objectDTO = CartItemDTO.builder().build();
        objectDTO = modelMapper.map(entity, CartItemDTO.class);
        return objectDTO;
    }

    private CartItem convertDtoToEntity(CartItemDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        CartItem entity = CartItem.builder().build();
        entity = modelMapper.map(objectDTO, CartItem.class);
        return entity;
    }

    public CartItemDTO getById(Integer id) {
        CartItem cartItem = cartItemDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(cartItem);
    }
    public List<CartItemDTO> getAll() {
        List<CartItem> all = cartItemDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        cartItemDAOImpl.deleteById(id);
    }
    public CartItemDTO createDto(CartItemDTO cartItemDTO) {
        CartItem cartItem = convertDtoToEntity(cartItemDTO);
        CartItem savedCart = cartItemDAOImpl.save(cartItem);
        return convertEntityToDto(savedCart);
    }
    public CartItemDTO updateDto(Integer id, CartItemDTO cartItemDTO) {
        cartItemDAOImpl.findById(id).orElseThrow();
        CartItem existingCart = convertDtoToEntity(cartItemDTO);
        existingCart.setCartId(id);
        CartItem updatedCart = cartItemDAOImpl.save(existingCart);
        return convertEntityToDto(updatedCart);
    }
}
