package org.example.service;

import org.example.DAO.Impl.FeedbackDAOImpl;
import org.example.DAO.dto.FeedbackDTO;
import org.example.model.Feedback;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class FeedbackServiceTest {
    @InjectMocks
    FeedbackService feedbackService;
    @Mock
    FeedbackDAOImpl feedbackDAOImpl;
    @Spy
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        feedbackService = new FeedbackService();
    }
    @Test
    void testGetById() {
        Feedback entity= new Feedback();
        FeedbackDTO dto = new FeedbackDTO();
        Mockito.when(feedbackDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, FeedbackDTO.class)).thenReturn(dto);
        FeedbackDTO byId = feedbackService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        Feedback entity = new Feedback();
        FeedbackDTO dto = new FeedbackDTO();
        Mockito.when(feedbackDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, FeedbackDTO.class)).thenReturn(dto);

        List<FeedbackDTO> all = feedbackService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        feedbackService.deleteById(Mockito.anyInt());
        Mockito.verify(feedbackDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        Feedback entity = new Feedback();
        FeedbackDTO dto = new FeedbackDTO();

        Mockito.when(modelMapper.map(dto, Feedback.class)).thenReturn(entity);
        Mockito.when(feedbackDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, FeedbackDTO.class)).thenReturn(dto);

        FeedbackDTO result = feedbackService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        Feedback entity = new Feedback();
        FeedbackDTO dto = new FeedbackDTO();
        Mockito.when(feedbackDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Feedback.class)).thenReturn(entity);
        Mockito.when(feedbackDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, FeedbackDTO.class)).thenReturn(dto);

        FeedbackDTO result = feedbackService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
