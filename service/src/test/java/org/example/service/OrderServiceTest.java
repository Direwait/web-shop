package org.example.service;

import org.example.DAO.Impl.OrderDAOImpl;
import org.example.DAO.dto.OrderDTO;
import org.example.model.Order;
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
public class OrderServiceTest {
    @InjectMocks
    OrderService orderService;
    @Mock
    OrderDAOImpl orderDAOImpl;
    @Spy
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        orderService = new OrderService();
    }
    @Test
    void testGetById() {
        Order entity= new Order();
        OrderDTO dto = new OrderDTO();
        Mockito.when(orderDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, OrderDTO.class)).thenReturn(dto);
        OrderDTO byId = orderService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        Order entity = new Order();
        OrderDTO dto = new OrderDTO();
        Mockito.when(orderDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, OrderDTO.class)).thenReturn(dto);

        List<OrderDTO> all = orderService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        orderService.deleteById(Mockito.anyInt());
        Mockito.verify(orderDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        Order entity = new Order();
        OrderDTO dto = new OrderDTO();

        Mockito.when(modelMapper.map(dto, Order.class)).thenReturn(entity);
        Mockito.when(orderDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, OrderDTO.class)).thenReturn(dto);

        OrderDTO result = orderService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        Order entity = new Order();
        OrderDTO dto = new OrderDTO();
        Mockito.when(orderDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Order.class)).thenReturn(entity);
        Mockito.when(orderDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, OrderDTO.class)).thenReturn(dto);

        OrderDTO result = orderService.updateDto(1, dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
