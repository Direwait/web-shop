package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.CategoryDAOImpl;
import org.example.DAO.Impl.ProductDAOImpl;
import org.example.DAO.dto.*;
import org.example.service.CategoryService;
import org.example.service.ProductService;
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
public class ProductServiceTest {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @Autowired
    ProductDAOImpl productDAO;
    @Autowired
    CategoryDAOImpl categoryDAO;

    ProductDTO productDTO;
    CategoryDTO categoryDTO;


    @BeforeEach
     void setUp() {
        categoryDTO = CategoryDTO.builder()
                .categoryId(1)
                .name("qwer")
                .build();

        productDTO = ProductDTO.builder()
                .productId(1)
                .categoryId(1)
                .productName("qwrey")
                .productImg("url")
                .productPrice(12)
                .build();

        categoryService.createDto(categoryDTO);
        productService.createDto(productDTO);
    }

    @AfterEach
    void cleanUp() {
        productDAO.deleteAll();
        categoryDAO.deleteAll();
    }

    @Test
    void testCreateDto() {
        var createdProduct = productService.createDto(productDTO);

        Assertions.assertNotNull(createdProduct);

    }

    @Test
    void testGetById() {
        var product = productService.getById(1);

        Assertions.assertNotNull(product);
    }

    @Test
    void testGetAll() {
        List<ProductDTO> all = productService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testUpdateDto() {
        ProductDTO updatedProductDTO = ProductDTO.builder()
                .productId(1)
                .categoryId(1)
                .productName("updated-product")
                .productImg("updated-url")
                .productPrice(13)
                .build();

        var updatedProduct = productService.updateDto(1, updatedProductDTO);

        Assertions.assertNotNull(updatedProduct);
    }

    @Test
    void testDeleteById() {
        productService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            productService.getById(1);
        });
    }
}