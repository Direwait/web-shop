package service.main.org.example.service;

import org.example.BootStarter;
import org.example.DAO.dto.FeedbackDTO;
import org.example.service.FeedbackService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@SpringBootTest(classes = BootStarter.class)
@Transactional
public class F_FeedbackServiceTest {

    @Autowired
    private FeedbackService feedbackService;

    static FeedbackDTO feedbackDTO;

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

    @Test
    void testGetById() {
        feedbackService.createDto(feedbackDTO);
        FeedbackDTO byId = feedbackService.getById(2);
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
        Assertions.assertNotNull(feedbackDTO);
    }

    @Test
    void testUpdateDto() {
        FeedbackDTO result = feedbackService.updateDto(1, feedbackDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(feedbackDTO, result);
    }
}
