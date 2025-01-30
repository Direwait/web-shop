package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductOrderCompDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.ProductOrderCompDTO;
import org.example.model.CartItem;
import org.example.model.Client;
import org.example.model.ProductOrderComp;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class ProductOrderCompService {
    @Autowired
    private ProductOrderCompDAOImpl productOrderCompDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private ProductOrderCompDTO convertEntityToDto(ProductOrderComp entity){
        ProductOrderCompDTO objectDTO = ProductOrderCompDTO.builder().build();
        objectDTO = modelMapper.map(entity, ProductOrderCompDTO.class);
        return objectDTO;
    }

    private ProductOrderComp convertDtoToEntity(ProductOrderCompDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        ProductOrderComp entity = ProductOrderComp.builder().build();
        entity = modelMapper.map(objectDTO, ProductOrderComp.class);
        return entity;
    }

    public ProductOrderCompDTO getById(Integer id) {
        var productOrderComp = productOrderCompDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(productOrderComp);
    }
    public List<ProductOrderCompDTO> getAll() {
        var all = productOrderCompDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        productOrderCompDAOImpl.deleteById(id);
    }
    public ProductOrderCompDTO createDto(ProductOrderCompDTO productOrderCompDTO) {
        var productOrderComp = convertDtoToEntity(productOrderCompDTO);
        var save = productOrderCompDAOImpl.save(productOrderComp);
        return convertEntityToDto(save);
    }
    public ProductOrderCompDTO updateDto(Integer id, ProductOrderCompDTO productOrderCompDTO) {
        productOrderCompDAOImpl.findById(id).orElseThrow();
        var productOrderComp = convertDtoToEntity(productOrderCompDTO);
        productOrderComp.setOrderId(id);
        var save = productOrderCompDAOImpl.save(productOrderComp);
        return convertEntityToDto(save);
    }
}
