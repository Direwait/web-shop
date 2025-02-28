package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.RewardDTO;
import org.example.service.ClientService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class ClientServiceTest {

    @Autowired
    private ClientService clientService;

    static ClientDTO clientDTO;

    @BeforeEach
    void setUp() {
        clientDTO = ClientDTO.builder()
                .clientId(100)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail")
                .clientPoints(0)
                .build();

        clientService.createDto(clientDTO);
    }

    @Test
    void testGetById() {
        clientService.createDto(clientDTO);
        ClientDTO byId = clientService.getById(2);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        List<ClientDTO> all = clientService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        clientService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            clientService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(clientDTO);
    }

    @Test
    void testUpdateDto() {
        ClientDTO result = clientService.updateDto(100, clientDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(clientDTO, result);
    }
}
