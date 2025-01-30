package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.OrderDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.OrderDTO;
import org.example.model.CartItem;
import org.example.model.Client;
import org.example.model.Order;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class OrderService {
    @Autowired
    private OrderDAOImpl orderDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private OrderDTO convertEntityToDto(Order entity){
        OrderDTO objectDTO = OrderDTO.builder().build();
        objectDTO = modelMapper.map(entity, OrderDTO.class);
        return objectDTO;
    }

    private Order convertDtoToEntity(OrderDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        Order entity = Order.builder().build();
        entity = modelMapper.map(objectDTO, Order.class);
        return entity;
    }

    public OrderDTO getById(Integer id) {
        Order order = orderDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(order);
    }
    public List<OrderDTO> getAll() {
        List<Order> all = orderDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        orderDAOImpl.deleteById(id);
    }
    public OrderDTO createDto(OrderDTO orderDTO) {
        Order order = convertDtoToEntity(orderDTO);
        Order save = orderDAOImpl.save(order);
        return convertEntityToDto(save);
    }
    public OrderDTO updateDto(Integer id, OrderDTO orderDTO) {
        orderDAOImpl.findById(id).orElseThrow();
        Order order = convertDtoToEntity(orderDTO);
        order.setClientId(id);
        Order save = orderDAOImpl.save(order);
        return convertEntityToDto(save);
    }
}
