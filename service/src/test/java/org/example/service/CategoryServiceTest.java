package org.example.service;

import org.example.DAO.Impl.CategoryDAOImpl;
import org.example.DAO.dto.CategoryDTO;
import org.example.model.Category;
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
public class CategoryServiceTest {

    @InjectMocks
    CategoryService categoryService;
    @Mock
    CategoryDAOImpl categoryDAOImpl;
    @Spy
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        categoryService = new CategoryService();
    }

    @Test
    void getById() {
        Category entity= new Category();
        CategoryDTO dto = new CategoryDTO();
        Mockito.when(categoryDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, CategoryDTO.class)).thenReturn(dto);

        CategoryDTO byId = categoryService.getById(Mockito.anyInt());
        Assertions.assertNotNull(byId);
    }

    @Test
    void getAll() {
        Category entity = new Category();
        CategoryDTO dto = new CategoryDTO();
        Mockito.when(categoryDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, CategoryDTO.class)).thenReturn(dto);

        List<CategoryDTO> all = categoryService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void deleteById() {
        categoryService.deleteById(Mockito.anyInt());
        Mockito.verify(categoryDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void createDto() {
        Category entity = new Category();
        CategoryDTO dto = new CategoryDTO();

        Mockito.when(modelMapper.map(dto, Category.class)).thenReturn(entity);
        Mockito.when(categoryDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, CategoryDTO.class)).thenReturn(dto);

        CategoryDTO result = categoryService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void updateDto() {
        Category entity = new Category();
        CategoryDTO dto = new CategoryDTO();

        Mockito.when(categoryDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Category.class)).thenReturn(entity);
        Mockito.when(categoryDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, CategoryDTO.class)).thenReturn(dto);

        CategoryDTO result = categoryService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
