package org.example.service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.dto.ClientDTO;
import org.example.jwt.JwtService;
import org.example.model.Client;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Getter
@Service
@RequiredArgsConstructor
public class ClientService {
   final private ClientDAOImpl clientDAOImpl;
   final private ModelMapper modelMapper;
   final private JwtService jwtService;
   final private PasswordEncoder passwordEncoder;


    private ClientDTO convertEntityToDto(Client entity){
        return modelMapper.map(entity, ClientDTO.class);
    }

    private Client convertDtoToEntity(ClientDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(objectDTO, Client.class);
    }

    public ClientDTO getById(Integer id) {
        Client client = clientDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(client);
    }

    public List<ClientDTO> getAll() {
        List<Client> all = clientDAOImpl.findAll();
        return all.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteById(Integer id) {
        clientDAOImpl.deleteById(id);
    }

    @Transactional
    public ClientDTO createDto(ClientDTO clientDTO) {
        Client client = convertDtoToEntity(clientDTO);
        client.setClientPassword(passwordEncoder.encode(client.getClientPassword()));
        Client save = clientDAOImpl.save(client);
        return convertEntityToDto(save);
    }

    @Transactional
    public ClientDTO updateDto(Integer id, ClientDTO clientDTO) {
        clientDAOImpl.findById(id).orElseThrow();
        Client client = convertDtoToEntity(clientDTO);
        client.setClientId(id);
        Client save = clientDAOImpl.save(client);
        return convertEntityToDto(save);
    }
}
