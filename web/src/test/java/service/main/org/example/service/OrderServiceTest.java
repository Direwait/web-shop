package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.Impl.OrderDAOImpl;
import org.example.DAO.dto.*;
import org.example.service.ClientService;
import org.example.service.OrderService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@SpringBootTest(classes = BootStarter.class)
@Transactional
public class OrderServiceTest {

    @Autowired
    private OrderService orderService;
    @Autowired
    private ClientService clientService;

    @Autowired
    ClientDAOImpl clientDAO;
    @Autowired
    OrderDAOImpl orderDAO;

    OrderDTO orderDTO;
    ClientDTO clientDTO;

    @BeforeEach
    void setUp() {
        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();
        orderDTO = OrderDTO.builder()
                .clientId(1)
                .orderId(1)
                .build();

        clientService.createDto(clientDTO);
        orderService.createDto(orderDTO);
    }

    @AfterEach
    void cleanUp() {
        orderDAO.deleteAll();
        clientDAO.deleteAll();
    }

    @Test
    void testGetById() {
        OrderDTO byId = orderService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        List<OrderDTO> all = orderService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        orderService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            orderService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(orderService.createDto(orderDTO));
    }

    @Test
    void testUpdateDto() {
        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        OrderDTO cartDTO = OrderDTO.builder()
                .orderId(1)
                .clientId(1)
                .build();

        clientService.createDto(clientDTO);
        orderService.createDto(cartDTO);

        OrderDTO updatedDTO = OrderDTO.builder()
                .orderId(2)
                .clientId(1)
                .build();
        OrderDTO result = orderService.updateDto(1, updatedDTO);
        Assertions.assertNotNull(result);
    }
}
