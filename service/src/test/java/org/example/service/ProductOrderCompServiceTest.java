package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ProductOrderCompDAOImpl;
import org.example.DAO.dto.ProductOrderCompDTO;
import org.example.model.ProductOrderComp;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return modelMapper.map(entity, ProductOrderCompDTO.class);
    }

    private ProductOrderComp convertDtoToEntity(ProductOrderCompDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(objectDTO, ProductOrderComp.class);
    }

    public ProductOrderCompDTO getById(Integer id) {
        var productOrderComp = productOrderCompDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(productOrderComp);
    }

    public List<ProductOrderCompDTO> getAll() {
        var all = productOrderCompDAOImpl.findAll();
        return all.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteById(Integer id) {
        productOrderCompDAOImpl.deleteById(id);
    }

    @Transactional
    public ProductOrderCompDTO createDto(ProductOrderCompDTO productOrderCompDTO) {
        var productOrderComp = convertDtoToEntity(productOrderCompDTO);
        var save = productOrderCompDAOImpl.save(productOrderComp);
        return convertEntityToDto(save);
    }

    @Transactional
    public ProductOrderCompDTO updateDto(Integer id, ProductOrderCompDTO productOrderCompDTO) {
        productOrderCompDAOImpl.findById(id).orElseThrow();
        var productOrderComp = convertDtoToEntity(productOrderCompDTO);
        productOrderComp.setOrderId(id);
        var save = productOrderCompDAOImpl.save(productOrderComp);
        return convertEntityToDto(save);
    }
}
