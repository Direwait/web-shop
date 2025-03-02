package service.main.org.example.service;


import jakarta.transaction.Transactional;
import org.example.BootStarter;

import org.example.DAO.Impl.*;
import org.example.DAO.dto.*;
import org.example.service.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.Rollback;


import java.util.List;
import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class CartItemServiceTest {

    @Autowired
    private CartItemService cartItemService;
    @Autowired
    private CartService cartService;
    @Autowired
    private ProductService productService;
    @Autowired
    private ClientService clientService;
    @Autowired
    private CategoryService categoryService;

    @Autowired
    CartItemDAOImpl cartItemDAO;
    @Autowired
    CartDAOImpl cartDAO;
    @Autowired
    ProductDAOImpl productDAO;
    @Autowired
    ClientDAOImpl clientDAO;
    @Autowired
    CategoryDAOImpl categoryDAO;

    private CartItemDTO cartItemDTO;
    private CartDTO cartDTO;
    private ProductDTO productDTO;
    private ClientDTO clientDTO;
    private CategoryDTO categoryDTO;

    @BeforeEach
    void setUp() {
        // Создаем категорию
        categoryDTO = CategoryDTO.builder()
                .categoryId(1)
                .name("test-category")
                .build();
        categoryDTO = categoryService.createDto(categoryDTO);

        // Создаем клиента
        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientFirstName("test-first")
                .clientLastName("test-last")
                .clientAddress("test-address")
                .clientPassword("test-password")
                .clientMail("test@mail.com")
                .clientPoints(0)
                .build();
        clientDTO = clientService.createDto(clientDTO);

        // Создаем продукт
        productDTO = ProductDTO.builder()
                .productId(1)
                .productName("test-product")
                .productPrice(2)
                .productImg("test-url")
                .categoryId(1)
                .build();
        productDTO = productService.createDto(productDTO);

        // Создаем корзину
        cartDTO = CartDTO.builder()
                .cartId(1)
                .clientId(1)
                .build();
        cartDTO = cartService.createDto(cartDTO);

        // Создаем элемент корзины
        cartItemDTO = CartItemDTO.builder()
                .cartItemId(1)
                .cartId(1)
                .productId(1)
                .cartItemQuantity(1)
                .build();
        cartItemDTO = cartItemService.createDto(cartItemDTO);
    }

    @AfterEach
    void cleanUp() {
        cartItemDAO.deleteAll();
        cartDAO.deleteAll();
        productDAO.deleteAll();
        categoryDAO.deleteAll();
        clientDAO.deleteAll();
    }

    @Test
    void testGetById() {
        var byId = cartItemService.getById(1);
        Assertions.assertNotNull(byId);
        Assertions.assertEquals(1, byId.getCartItemId());
        Assertions.assertEquals(1, byId.getCartId());
        Assertions.assertEquals(1, byId.getProductId());
        Assertions.assertEquals(1, byId.getCartItemQuantity());
    }

    @Test
    void testGetAll() {
        List<CartItemDTO> all = cartItemService.getAll();
        Assertions.assertFalse(all.isEmpty());
        Assertions.assertTrue(all.size() >= 1);
    }

    @Test
    void testCreateDto() {
        CartItemDTO newCartItem = CartItemDTO.builder()
                .cartItemId(2)
                .cartId(1)
                .productId(1)
                .cartItemQuantity(2)
                .build();

        var createdItem = cartItemService.createDto(newCartItem);
        Assertions.assertNotNull(createdItem);
        Assertions.assertEquals(2, createdItem.getCartItemId());
        Assertions.assertEquals(1, createdItem.getCartId());
        Assertions.assertEquals(1, createdItem.getProductId());
        Assertions.assertEquals(2, createdItem.getCartItemQuantity());
    }

    @Test
    void testUpdateDto() {
        CartItemDTO updatedItem = CartItemDTO.builder()
                .cartItemId(1)
                .cartId(1)
                .productId(1)
                .cartItemQuantity(100)
                .build();

        var updated = cartItemService.updateDto(1, updatedItem);
        Assertions.assertNotNull(updated);
        Assertions.assertEquals(1, updated.getCartItemId());
        Assertions.assertEquals(1, updated.getCartId());
        Assertions.assertEquals(1, updated.getProductId());
        Assertions.assertEquals(100, updated.getCartItemQuantity());
    }

    @Test
    void testDeleteById() {
        cartItemService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            cartItemService.getById(1);
        });
    }
}