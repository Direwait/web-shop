package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.OrderDTO;
import org.example.DAO.dto.TransactionDTO;
import org.example.service.ClientService;
import org.example.service.OrderService;
import org.example.service.TransactionService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private ClientService clientService;

    @Test
    void testGetById() {
        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(2)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail")
                .clientPoints(0)
                .build();
        clientService.createDto(clientDTO);

        OrderDTO orderDTO = OrderDTO.builder()
                .clientId(2)
                .orderId(3)
                .build();

        orderService.createDto(orderDTO);
        TransactionDTO transactionDTO = TransactionDTO.builder()
                .transactionId(2)
                .transactionDate(Date.valueOf(LocalDate.now()))
                .transactionAmount(1)
                .transactionPoints(0)
                .orderId(1)
                .build();

        transactionService.createDto(transactionDTO);
        TransactionDTO byId = transactionService.getById(2);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testDeleteById() {
        transactionService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            transactionService.getById(1);
        });
    }

    @Test
    void testCreateDto() {

        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail")
                .clientPoints(0)
                .build();
        OrderDTO orderDTO = OrderDTO.builder()
                .clientId(1)
                .orderId(1)
                .build();
        TransactionDTO transactionDTO = TransactionDTO.builder()
                .transactionId(1)
                .transactionDate(Date.valueOf(LocalDate.now()))
                .transactionAmount(1)
                .transactionPoints(0)
                .orderId(1)
                .build();

        Assertions.assertNotNull(transactionDTO);
    }

}
