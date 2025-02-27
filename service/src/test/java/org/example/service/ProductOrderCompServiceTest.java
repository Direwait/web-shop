package org.example.service;

import org.example.DAO.Impl.ProductOrderCompDAOImpl;
import org.example.DAO.dto.ProductOrderCompDTO;
import org.example.model.ProductOrderComp;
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
public class ProductOrderCompServiceTest {

    @InjectMocks
    ProductOrderCompService productOrderCompService;
    @Mock
    ProductOrderCompDAOImpl productOrderCompDAOImpl;
    @Mock
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        productOrderCompService = new ProductOrderCompService();
    }

    @Test
    void testGetById() {
        var entity= new ProductOrderComp();
        var dto = new ProductOrderCompDTO();
        Mockito.when(productOrderCompDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, ProductOrderCompDTO.class)).thenReturn(dto);
        var byId = productOrderCompService.getById(1);
        Assertions.assertNotNull(byId);
        Assertions.assertEquals(new ProductOrderCompDTO(),byId);
    }

    @Test
    void testGetAll() {
        var entity = new ProductOrderComp();
        var dto = new ProductOrderCompDTO();
        Mockito.when(productOrderCompDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, ProductOrderCompDTO.class)).thenReturn(dto);

        List<ProductOrderCompDTO> all = productOrderCompService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        productOrderCompService.deleteById(Mockito.anyInt());
        Mockito.verify(productOrderCompDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        var entity = new ProductOrderComp();
        var dto = new ProductOrderCompDTO();

        Mockito.when(modelMapper.map(dto, ProductOrderComp.class)).thenReturn(entity);
        Mockito.when(productOrderCompDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, ProductOrderCompDTO.class)).thenReturn(dto);

        var result = productOrderCompService.createDto(dto);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }

    @Test
    void testUpdateDto() {
        var entity = new ProductOrderComp();
        var dto = new ProductOrderCompDTO();
        Mockito.when(productOrderCompDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, ProductOrderComp.class)).thenReturn(entity);
        Mockito.when(productOrderCompDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, ProductOrderCompDTO.class)).thenReturn(dto);

        var result = productOrderCompService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
