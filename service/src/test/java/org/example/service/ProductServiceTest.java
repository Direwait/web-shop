package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductDAOImpl;
import org.example.DAO.dto.ProductDTO;
import org.example.model.Product;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return modelMapper.map(entity, ProductDTO.class);
    }

    private Product convertDtoToEntity(ProductDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(objectDTO, Product.class);
    }

    public ProductDTO getById(Integer id) {
        Product product = productDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(product);
    }
    public List<ProductDTO> getAll() {
        List<Product> all = productDAOImpl.findAll();
        return all.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteById(Integer id) {
        productDAOImpl.deleteById(id);
    }

    @Transactional
    public ProductDTO createDto(ProductDTO clientDTO) {
        Product product = convertDtoToEntity(clientDTO);
        Product save = productDAOImpl.save(product);
        return convertEntityToDto(save);
    }
    @Transactional
    public ProductDTO updateDto(Integer id, ProductDTO productDTO) {
        productDAOImpl.findById(id).orElseThrow();
        Product product = convertDtoToEntity(productDTO);
        product.setProductId(id);
        Product save = productDAOImpl.save(product);
        return convertEntityToDto(save);
    }
}
