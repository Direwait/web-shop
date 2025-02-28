package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.CartDAOImpl;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.dto.*;
import org.example.service.CartService;
import org.example.service.ClientService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class CartServiceTest {

    @Autowired
    private CartService cartService;
    @Autowired
    private ClientService clientService;

    @Autowired
    private CartDAOImpl cartDAO;
    @Autowired
    private ClientDAOImpl clientDAO;

    @BeforeEach
    void setUp() {
       cartService.getCartDAOImpl().deleteAll();
       clientService.getClientDAOImpl().deleteAll();
    }

    @Test
    void testDeleteById() {
        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(30)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        CartDTO cartDTO = CartDTO.builder()
                .cartId(30)
                .clientId(30)
                .build();

        clientService.createDto(clientDTO);
        cartService.createDto(cartDTO);
        cartService.deleteById(30);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            cartService.getById(30);
        });
    }

    @Test
    void testCreateDto() {
        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(40)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        CartDTO cartDTO = CartDTO.builder()
                .cartId(40)
                .clientId(40)
                .build();

        clientService.createDto(clientDTO);
        cartService.createDto(cartDTO);
        Assertions.assertNotNull(cartDTO);
    }

    @Test
    void testUpdateDto() {
        ClientDTO clientDTO = ClientDTO.builder()
                .clientId(20)
                .clientAddress("address")
                .clientPassword("password")
                .clientMail("mail")
                .clientLastName("lastName")
                .clientFirstName("firstName")
                .clientPoints(0)
                .build();

        CartDTO cartDTO = CartDTO.builder()
                .cartId(20)
                .clientId(20)
                .build();

        clientService.createDto(clientDTO);
        cartService.createDto(cartDTO);

        CartDTO updatedDTO = CartDTO.builder()
                .cartId(10)
                .clientId(10)
                .build();
        CartDTO result = cartService.updateDto(10, updatedDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(10, result.getCartId());
    }
}