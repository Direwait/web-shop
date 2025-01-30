package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.CategoryDTO;
import org.example.DAO.dto.ClientDTO;
import org.example.model.CartItem;
import org.example.model.Category;
import org.example.model.Client;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class ClientService {
    @Autowired
    private ClientDAOImpl clientDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private ClientDTO convertEntityToDto(Client entity){
        ClientDTO objectDTO = ClientDTO.builder().build();
        objectDTO = modelMapper.map(entity, ClientDTO.class);
        return objectDTO;
    }

    private Client convertDtoToEntity(ClientDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        Client entity = Client.builder().build();
        entity = modelMapper.map(objectDTO, Client.class);
        return entity;
    }

    public ClientDTO getById(Integer id) {
        Client client = clientDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(client);
    }
    public List<ClientDTO> getAll() {
        List<Client> all = clientDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        clientDAOImpl.deleteById(id);
    }
    public ClientDTO createDto(ClientDTO clientDTO) {
        Client category = convertDtoToEntity(clientDTO);
        Client save = clientDAOImpl.save(category);
        return convertEntityToDto(save);
    }
    public ClientDTO updateDto(Integer id, ClientDTO clientDTO) {
        clientDAOImpl.findById(id).orElseThrow();
        Client client = convertDtoToEntity(clientDTO);
        client.setClientId(id);
        Client save = clientDAOImpl.save(client);
        return convertEntityToDto(save);
    }
}
