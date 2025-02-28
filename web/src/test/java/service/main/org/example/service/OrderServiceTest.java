package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.*;
import org.example.service.ClientService;
import org.example.service.OrderService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class OrderServiceTest {

    @Autowired
    private OrderService orderService;
    @Autowired
    private ClientService clientService;

    @Test
    void testGetById() {
        OrderDTO orderDTO = OrderDTO.builder()
                .clientId(2)
                .orderId(3)
                .build();

        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(2)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        clientService.createDto(clientDTO);
        orderService.createDto(orderDTO);

        OrderDTO byId = orderService.getById(3);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        OrderDTO orderDTO = OrderDTO.builder()
                .clientId(5)
                .orderId(4)
                .build();

        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(5)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        clientService.createDto(clientDTO);
        orderService.createDto(orderDTO);

        List<OrderDTO> all = orderService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(3)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        OrderDTO orderDTO = OrderDTO.builder()
                .clientId(3)
                .orderId(3)
                .build();

        clientService.createDto(clientDTO);
        orderService.createDto(orderDTO);
        orderService.deleteById(3);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            orderService.getById(3);
        });
    }

    @Test
    void testCreateDto() {
        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(4)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        OrderDTO orderDTO = OrderDTO.builder()
                .clientId(4)
                .orderId(4)
                .build();

        clientService.createDto(clientDTO);
        orderService.createDto(orderDTO);
        Assertions.assertNotNull(orderDTO);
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