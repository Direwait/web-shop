package org.example.service;

import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.dto.ClientDTO;
import org.example.model.Client;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ClientServiceTest {

    @InjectMocks
    ClientService clientService;
    @Mock
    ClientDAOImpl clientDAOImpl;
    @Mock
    ModelMapper modelMapper;
    @Mock
    PasswordEncoder passwordEncoder;

    @BeforeAll
    void setUp(){
        clientService = new ClientService();
    }

    @Test
    void testGetById() {
        Client entity = new Client();
        ClientDTO dto = new ClientDTO();
        Mockito.when(clientDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, ClientDTO.class)).thenReturn(dto);

        ClientDTO byId = clientService.getById(Mockito.anyInt());
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        Client entity = new Client();
        ClientDTO dto = new ClientDTO();
        Mockito.when(clientDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, ClientDTO.class)).thenReturn(dto);

        List<ClientDTO> all = clientService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        clientService.deleteById(Mockito.anyInt());
        Mockito.verify(clientDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        Client entity = new Client();
        ClientDTO dto = new ClientDTO();
        Mockito.when(modelMapper.map(dto, Client.class)).thenReturn(entity);
        Mockito.when(clientDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, ClientDTO.class)).thenReturn(dto);

        ClientDTO result = clientService.createDto(dto);

        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        Client entity = new Client();
        ClientDTO dto = new ClientDTO();


        Mockito.when(clientDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Client.class)).thenReturn(entity);
        Mockito.when(clientDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, ClientDTO.class)).thenReturn(dto);

        ClientDTO result = clientService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
