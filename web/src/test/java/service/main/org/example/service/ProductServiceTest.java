package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.*;
import org.example.service.CategoryService;
import org.example.service.ProductService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class ProductServiceTest {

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
    void testGetById() {
        categoryService.createDto(categoryDTO);
        productService.createDto(productDTO);

        ProductDTO byId = productService.getById(1);
        Assertions.assertNotNull(byId);
        Assertions.assertEquals(1, byId.getProductId());
        Assertions.assertEquals("qwrey", byId.getProductName());
    }

    @Test
    void testGetAll() {
        productDTO.setCategoryId(2);
        productService.createDto(productDTO);
        List<ProductDTO> all = productService.getAll();
        Assertions.assertFalse(all.isEmpty());
        Assertions.assertEquals(1, all.size());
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