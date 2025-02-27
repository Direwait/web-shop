package org.example.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.DAO.Impl.CartDAOImpl;
import org.example.DAO.dto.CartDTO;
import org.example.model.Cart;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Getter
@Service
public class CartService {
    @Autowired
    private CartDAOImpl cartDAOImpl;
    @Autowired
    private  ModelMapper modelMapper;

    private CartDTO convertEntityToDto(Cart entity){
        return modelMapper.map(entity, CartDTO.class);
    }

    private Cart convertDtoToEntity(CartDTO objectDTO) {
        return modelMapper.map(objectDTO, Cart.class);
    }

    public CartDTO getById(Integer id) {
        Cart cart = cartDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(cart);
    }

    public List<CartDTO> getAll() {
        List<Cart> carts = cartDAOImpl.findAll();
        return carts.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteById(Integer id) {
        cartDAOImpl.deleteById(id);
    }

    @Transactional
    public CartDTO createDto(CartDTO cartDTO) {
        Cart cart = convertDtoToEntity(cartDTO);
        Cart savedCart = cartDAOImpl.save(cart);
        return convertEntityToDto(savedCart);
    }

    @Transactional
    public CartDTO updateDto(Integer id, CartDTO cartDTO) {
        cartDAOImpl.findById(id).orElseThrow();
        Cart existingCart = convertDtoToEntity(cartDTO);
        existingCart.setCartId(id);
        Cart updatedCart = cartDAOImpl.save(existingCart);
        return convertEntityToDto(updatedCart);
    }
}
