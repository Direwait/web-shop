package org.example.service;

import org.example.DAO.Impl.CartDAOImpl;
import org.example.DAO.dto.CartDTO;
import org.example.model.Cart;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;


@ExtendWith(MockitoExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CartServiceTest {

    @InjectMocks
    CartService cartService;
    @Mock
    CartDAOImpl cartDAOImpl;
    @Mock
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        cartService = new CartService();
    }

    @Test
    void testGetById() {
        Cart entity= new Cart();
        CartDTO dto = new CartDTO();

        Mockito.when(cartDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, CartDTO.class)).thenReturn(dto);

        CartDTO byId = cartService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        Cart entity= new Cart();
        CartDTO dto=new CartDTO();

        Mockito.when(cartDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, CartDTO.class)).thenReturn(dto);

        List<CartDTO> all = cartService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        cartService.deleteById(Mockito.anyInt());
        Mockito.verify(cartDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        Cart entity = new Cart();
        CartDTO dto = new CartDTO();

        Mockito.when(modelMapper.map(dto, Cart.class)).thenReturn(entity);
        Mockito.when(cartDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, CartDTO.class)).thenReturn(dto);

        CartDTO result = cartService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        Cart entity = new Cart();
        CartDTO dto = new CartDTO();


        Mockito.when(cartDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Cart.class)).thenReturn(entity);
        Mockito.when(cartDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, CartDTO.class)).thenReturn(dto);

        CartDTO result = cartService.updateDto(1, dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
