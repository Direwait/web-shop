package org.example.service;

import org.example.DAO.Impl.ProductDAOImpl;
import org.example.DAO.dto.ProductDTO;
import org.example.model.Product;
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
public class ProductServiceTest {

    @InjectMocks
    ProductService productService;
    @Mock
    ProductDAOImpl productDAOImpl;
    @Mock
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        productService = new ProductService();
    }

    @Test
    void testGetById() {
        Product entity= new Product();
        ProductDTO dto = new ProductDTO();
        Mockito.when(productDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, ProductDTO.class)).thenReturn(dto);
        ProductDTO byId = productService.getById(Mockito.anyInt());
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        Product entity = new Product();
        ProductDTO dto = new ProductDTO();
        Mockito.when(productDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, ProductDTO.class)).thenReturn(dto);

        List<ProductDTO> all = productService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        productService.deleteById(Mockito.anyInt());
        Mockito.verify(productDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        Product entity = new Product();
        ProductDTO dto = new ProductDTO();

        Mockito.when(modelMapper.map(dto, Product.class)).thenReturn(entity);
        Mockito.when(productDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, ProductDTO.class)).thenReturn(dto);

        ProductDTO result = productService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        Product entity = new Product();
        ProductDTO dto = new ProductDTO();
        Mockito.when(productDAOImpl.findById(1)).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Product.class)).thenReturn(entity);
        Mockito.when(productDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, ProductDTO.class)).thenReturn(dto);

        ProductDTO result = productService.updateDto(1, dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
