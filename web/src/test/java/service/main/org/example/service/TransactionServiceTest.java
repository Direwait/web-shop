package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.Impl.OrderDAOImpl;
import org.example.DAO.Impl.TransactionDAOImpl;
import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.OrderDTO;
import org.example.DAO.dto.RewardDTO;
import org.example.DAO.dto.TransactionDTO;
import org.example.service.ClientService;
import org.example.service.OrderService;
import org.example.service.TransactionService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@SpringBootTest(classes = BootStarter.class)
@Transactional
public class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private ClientService clientService;

    @Autowired
    OrderDAOImpl orderDAO;
    @Autowired
    TransactionDAOImpl transactionDAO;
    @Autowired
    ClientDAOImpl clientDAO;

    ClientDTO clientDTO;
    OrderDTO orderDTO;
    TransactionDTO transactionDTO;

    @BeforeEach
    void setUp() {
        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail")
                .clientPoints(0)
                .build();
        orderDTO = OrderDTO.builder()
                .clientId(1)
                .orderId(1)
                .build();
        transactionDTO = TransactionDTO.builder()
                .transactionId(1)
                .transactionDate(Date.valueOf(LocalDate.now()))
                .transactionAmount(1)
                .transactionPoints(0)
                .orderId(1)
                .build();

        clientService.createDto(clientDTO);
        orderService.createDto(orderDTO);
        transactionService.createDto(transactionDTO);
    }

    @AfterEach
    void cleanUp() {
        transactionDAO.deleteAll();
        orderDAO.deleteAll();
        clientDAO.deleteAll();
    }

    @Test
    void testGetById() {
        TransactionDTO byId = transactionService.getById(1);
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
        Assertions.assertNotNull(transactionService.createDto(transactionDTO));
    }

    @Test
    void testGetAll() {
        List<TransactionDTO> all = transactionService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }
}

