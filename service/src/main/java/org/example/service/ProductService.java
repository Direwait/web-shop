package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.ProductDTO;
import org.example.DAO.dto.ProductOrderCompDTO;
import org.example.model.CartItem;
import org.example.model.Client;
import org.example.model.Product;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class ProductService {
    @Autowired
    private ProductDAOImpl productDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private ProductDTO convertEntityToDto(Product entity){
        ProductDTO objectDTO = ProductDTO.builder().build();
        objectDTO = modelMapper.map(entity, ProductDTO.class);
        return objectDTO;
    }

    private Product convertDtoToEntity(ProductDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        Product entity = Product.builder().build();
        entity = modelMapper.map(objectDTO, Product.class);
        return entity;
    }

    public ProductDTO getById(Integer id) {
        Product product = productDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(product);
    }
    public List<ProductDTO> getAll() {
        List<Product> all = productDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        productDAOImpl.deleteById(id);
    }
    public ProductDTO createDto(ProductDTO clientDTO) {
        Product product = convertDtoToEntity(clientDTO);
        Product save = productDAOImpl.save(product);
        return convertEntityToDto(save);
    }
    public ProductDTO updateDto(Integer id, ProductDTO productDTO) {
        productDAOImpl.findById(id).orElseThrow();
        Product product = convertDtoToEntity(productDTO);
        product.setProductId(id);
        Product save = productDAOImpl.save(product);
        return convertEntityToDto(save);
    }
}
