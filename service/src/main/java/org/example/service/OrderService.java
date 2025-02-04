package org.example.service;

import jakarta.transaction.Transactional;
import lombok.Getter;
import org.example.DAO.Impl.OrderDAOImpl;
import org.example.DAO.dto.OrderDTO;
import org.example.model.Order;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
@Transactional
public class OrderService {
    @Autowired
    private OrderDAOImpl orderDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private OrderDTO convertEntityToDto(Order entity){
        return modelMapper.map(entity, OrderDTO.class);
    }

    private Order convertDtoToEntity(OrderDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(objectDTO, Order.class);
    }

    public OrderDTO getById(Integer id) {
        Order order = orderDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(order);
    }

    public List<OrderDTO> getAll() {
        List<Order> all = orderDAOImpl.findAll();
        return all.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }
    @Transactional
    public void deleteById(Integer id) {
        orderDAOImpl.deleteById(id);
    }
    @Transactional
    public OrderDTO createDto(OrderDTO orderDTO) {
        Order order = convertDtoToEntity(orderDTO);
        Order save = orderDAOImpl.save(order);
        return convertEntityToDto(save);
    }
    @Transactional
    public OrderDTO updateDto(Integer id, OrderDTO orderDTO) {
        orderDAOImpl.findById(id).orElseThrow();
        Order order = convertDtoToEntity(orderDTO);
        order.setClientId(id);
        Order save = orderDAOImpl.save(order);
        return convertEntityToDto(save);
    }
}
