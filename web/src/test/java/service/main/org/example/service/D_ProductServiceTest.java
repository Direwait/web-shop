package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.*;
import org.example.service.CategoryService;
import org.example.service.ProductService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class D_ProductServiceTest {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

   static private ProductDTO productDTO;
   static private CategoryDTO categoryDTO;

    @BeforeAll
    static void setUp() {
        productDTO = ProductDTO.builder()
                .productId(1)
                .categoryId(1)
                .productName("qwrey")
                .productImg("url")
                .productPrice(12)
                .build();

        categoryDTO = CategoryDTO.builder()
                .categoryId(1)
                .name("qwer")
                .build();
    }

    @Test
    void testDeleteById() {
        productService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            productService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(productDTO);
    }

}