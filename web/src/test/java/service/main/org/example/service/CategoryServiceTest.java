package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.CategoryDAOImpl;
import org.example.DAO.dto.CategoryDTO;
import org.example.service.CategoryService;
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
@SpringBootTest(classes = BootStarter.class)
@Transactional
public class CategoryServiceTest {

    @Autowired
    private CategoryService categoryService;
    @Autowired
    private CategoryDAOImpl categoryDAO;

    CategoryDTO categoryDTO;

    @BeforeEach
    void setUp() {
        categoryDTO = CategoryDTO.builder()
                .categoryId(1)
                .name("article")
                .build();

        categoryService.createDto(categoryDTO);
    }

    @AfterEach
    void cleanUp() {
        categoryDAO.deleteAll();
    }

    @Test
    void testGetById() {
        CategoryDTO byId = categoryService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        List<CategoryDTO> all = categoryService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        categoryService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            categoryService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(categoryService.createDto(categoryDTO));
    }

    @Test
    void testUpdateDto() {
        CategoryDTO result = categoryService.updateDto(1, categoryDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(categoryDTO, result);
    }
}
