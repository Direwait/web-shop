package org.example.service;

import org.example.DAO.Impl.CartItemDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.model.CartItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CartItemServiceTest {

    @InjectMocks
    CartItemService cartItemService;
    @Mock
    CartItemDAOImpl cartItemDAOImpl;
    @Spy
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        cartItemService = new CartItemService();
    }
    @Test
    void testGetById() {
        CartItem entity= new CartItem();
        CartItemDTO dto = new CartItemDTO();
        Mockito.when(cartItemDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, CartItemDTO.class)).thenReturn(dto);

        CartItemDTO byId = cartItemService.getById(Mockito.anyInt());
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        CartItem entity = new CartItem();
        CartItemDTO dto = new CartItemDTO();
        Mockito.when(cartItemDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, CartItemDTO.class)).thenReturn(dto);

        List<CartItemDTO> all = cartItemService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        cartItemService.deleteById(Mockito.anyInt());
        Mockito.verify(cartItemDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        CartItem entity = new CartItem();
        CartItemDTO dto = new CartItemDTO();

        Mockito.when(modelMapper.map(dto, CartItem.class)).thenReturn(entity);
        Mockito.when(cartItemDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, CartItemDTO.class)).thenReturn(dto);

        CartItemDTO result = cartItemService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        CartItem entity = new CartItem();
        CartItemDTO dto = new CartItemDTO();


        Mockito.when(cartItemDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, CartItem.class)).thenReturn(entity);
        Mockito.when(cartItemDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, CartItemDTO.class)).thenReturn(dto);

        CartItemDTO result = cartItemService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}