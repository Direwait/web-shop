package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.RewardDAOImpl;
import org.example.DAO.dto.RewardDTO;
import org.example.service.RewardService;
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
public class RewardServiceTest {

    @Autowired
    private RewardService rewardService;

    @Autowired
    private RewardDAOImpl rewardDAO;

    RewardDTO rewardDTO;

    @BeforeEach
    void setUp() {
        rewardDTO = RewardDTO.builder()
                .rewardId(1)
                .rewardDescription("123456")
                .RewardPointsRequired(100)
                .build();

        rewardService.createDto(rewardDTO);
    }

    @AfterEach
    void cleanUp() {
        rewardDAO.deleteAll();
    }

    @Test
    void testGetById() {
        RewardDTO byId = rewardService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        List<RewardDTO> all = rewardService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        rewardService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            rewardService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(rewardDTO);
    }

    @Test
    void testUpdateDto() {
        RewardDTO result = rewardService.updateDto(1, rewardDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(rewardDTO, result);
    }
}
