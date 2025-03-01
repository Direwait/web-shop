package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.ClientDTO;
import org.example.service.ClientService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@SpringBootTest(classes = BootStarter.class)
@Transactional
public class A_ClientServiceTest {

    @Autowired
    private ClientService clientService;

    ClientDTO clientDTO=clientDTO = ClientDTO.builder()
            .clientId(1)
            .clientAddress("address")
            .clientFirstName("name")
            .clientLastName("surname")
            .clientPassword("password")
            .clientMail("mail")
            .clientPoints(0)
            .build();

    @Test
    void testCreateDto() {
        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail")
                .clientPoints(0)
                .build();
        Assertions.assertNotNull(clientDTO);
    }

    @Test
    void testGetAll() {
        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail")
                .clientPoints(0)
                .build();
        clientService.createDto(clientDTO);
        List<ClientDTO> all = clientService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test()
    void testDeleteById() {
        clientService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            clientService.getById(1);
        });
    }
}
