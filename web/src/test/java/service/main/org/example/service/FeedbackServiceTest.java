package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.Impl.FeedbackDAOImpl;
import org.example.DAO.dto.FeedbackDTO;
import org.example.service.FeedbackService;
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
public class FeedbackServiceTest {

    @Autowired
    private FeedbackService feedbackService;
    @Autowired
    private FeedbackDAOImpl feedbackDAO;

    FeedbackDTO feedbackDTO;

    @BeforeEach
    void setUp() {
        feedbackDTO = FeedbackDTO.builder()
                .feedbackId(1)
                .clientId(1)
                .feedbackDate(Date.valueOf(LocalDate.now()))
                .feedbackComment("qwertyu")
                .feedbackRating(2)
                .build();

        feedbackService.createDto(feedbackDTO);
    }

    @AfterEach
    void cleanUp() {
        feedbackDAO.deleteAll();
    }

    @Test
    void testGetById() {
        var dto = feedbackService.createDto(feedbackDTO);

        var byId = feedbackService.getById(dto.getFeedbackId());
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        List<FeedbackDTO> all = feedbackService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        feedbackService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            feedbackService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(feedbackService.createDto(feedbackDTO));
    }

    @Test
    void testUpdateDto() {
        FeedbackDTO result = feedbackService.updateDto(1, feedbackDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(feedbackDTO, result);
    }
}
