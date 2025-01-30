package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CategoryDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.CategoryDTO;
import org.example.model.CartItem;
import org.example.model.Category;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class CategoryService {
    @Autowired
    private CategoryDAOImpl categoryDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private CategoryDTO convertEntityToDto(Category entity){
        CategoryDTO objectDTO = CategoryDTO.builder().build();
        objectDTO = modelMapper.map(entity, CategoryDTO.class);
        return objectDTO;
    }

    private Category convertDtoToEntity(CategoryDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        Category entity = Category.builder().build();
        entity = modelMapper.map(objectDTO, Category.class);
        return entity;
    }

    public CategoryDTO getById(Integer id) {
        Category category = categoryDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(category);
    }
    public List<CategoryDTO> getAll() {
        List<Category> all = categoryDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        categoryDAOImpl.deleteById(id);
    }
    public CategoryDTO createDto(CategoryDTO categoryDTO) {
        Category category = convertDtoToEntity(categoryDTO);
        Category save = categoryDAOImpl.save(category);
        return convertEntityToDto(save);
    }
    public CategoryDTO updateDto(Integer id, CategoryDTO categoryDTO) {
        categoryDAOImpl.findById(id).orElseThrow();
        Category category = convertDtoToEntity(categoryDTO);
        category.setCategoryId(id);
        Category updatedCart = categoryDAOImpl.save(category);
        return convertEntityToDto(updatedCart);
    }
}
