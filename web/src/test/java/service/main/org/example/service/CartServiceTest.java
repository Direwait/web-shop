package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.CartDAOImpl;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.dto.CartDTO;
import org.example.DAO.dto.ClientDTO;
import org.example.service.CartService;
import org.example.service.ClientService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
@SpringBootTest(classes = BootStarter.class)
public class CartServiceTest {
    @Autowired
    private ClientService clientService;
    @Autowired
    private CartService cartService;

    @Autowired
    ClientDAOImpl clientDAO;
    @Autowired
    CartDAOImpl cartDAO;

    ClientDTO clientDTO;
    CartDTO cartDTO;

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

        cartDTO = CartDTO.builder()
                .cartId(1)
                .clientId(1)
                .build();

        clientService.createDto(clientDTO);
        cartService.createDto(cartDTO);
    }

    @AfterEach
    void cleanUp() {
        cartDAO.deleteAll();
        clientDAO.deleteAll();
    }

    @Test
    void testGetById() {
        var byId = cartService.getById(1);

        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        List<CartDTO> all = cartService.getAll();

        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(cartService.createDto(cartDTO));
    }

    @Test
    void testUpdateDto() {
        CartDTO updatedCartDTO = CartDTO.builder()
                .cartId(1)
                .clientId(1)
                .build();

        var updatedCart = cartService.updateDto(1, updatedCartDTO);

        Assertions.assertNotNull(updatedCart);
        Assertions.assertEquals(1, updatedCart.getCartId());
        Assertions.assertEquals(1, updatedCart.getClientId());
    }

    @Test
    void testDeleteById() {
        cartService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            cartService.getById(1);
        });
    }
}