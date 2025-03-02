package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.dto.ClientDTO;
import org.example.service.ClientService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;


@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
@SpringBootTest(classes = BootStarter.class)
public class ClientServiceTest {

    @Autowired
    private ClientService clientService;

    @Autowired
    private ClientDAOImpl clientDAO;
    private ClientDTO clientDTO;

    @BeforeEach
    void setUp() {
        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail").
                clientPoints(0)
                .build();
    }

    @AfterEach
    void cleanUp() {
        clientDAO.deleteAll();
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(clientService.createDto(clientDTO));
    }

    @Test
    void testGetById(){
        var dto = clientService.createDto(clientDTO);

        var byId = clientService.getById(dto.getClientId());
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        clientService.createDto(clientDTO);

        List<ClientDTO> all = clientService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        clientService.createDto(clientDTO);

        clientService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            clientService.getById(1);
        });
    }

    @Test
    void testUpdateDto() {
        clientService.createDto(clientDTO);
        ClientDTO updatedClientDTO = ClientDTO.builder()
                .clientId(2)
                .clientAddress("new address")
                .clientFirstName("new name")
                .clientLastName("new surname")
                .clientPassword("new password")
                .clientMail("new mail")
                .clientPoints(0)
                .build();
        clientService.createDto(updatedClientDTO);
        var newDto = clientService.updateDto(2, clientDTO);

        Assertions.assertEquals("address", newDto.getClientAddress());
        Assertions.assertEquals("name", newDto.getClientFirstName());
        Assertions.assertEquals("surname", newDto.getClientLastName());
        Assertions.assertEquals("password", newDto.getClientPassword());
        Assertions.assertEquals("mail", newDto.getClientMail());
    }
}
