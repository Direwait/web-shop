package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.*;
import org.example.service.CartService;
import org.example.service.ClientService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class CartServiceTest {

    @Autowired
    private CartService cartService;
    @Autowired
    private ClientService clientService;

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

        CartDTO cartDTO = CartDTO.builder()
                .cartId(3)
                .clientId(3)
                .build();

        clientService.createDto(clientDTO);
        cartService.createDto(cartDTO);
        cartService.deleteById(3);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            cartService.getById(3);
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

        CartDTO cartDTO = CartDTO.builder()
                .cartId(4)
                .clientId(4)
                .build();

        clientService.createDto(clientDTO);
        cartService.createDto(cartDTO);
        Assertions.assertNotNull(cartDTO);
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

        CartDTO cartDTO = CartDTO.builder()
                .cartId(1)
                .clientId(1)
                .build();

        clientService.createDto(clientDTO);
        cartService.createDto(cartDTO);

        CartDTO updatedDTO = CartDTO.builder()
                .cartId(1)
                .clientId(1)
                .build();
        CartDTO result = cartService.updateDto(1, updatedDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.getCartId());
    }
}