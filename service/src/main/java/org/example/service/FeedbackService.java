package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.FeedbackDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.FeedbackDTO;
import org.example.model.CartItem;
import org.example.model.Client;
import org.example.model.Feedback;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Getter
@Service
public class FeedbackService {
    @Autowired
    private FeedbackDAOImpl feedbackDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private FeedbackDTO convertEntityToDto(Feedback entity){
        FeedbackDTO objectDTO = FeedbackDTO.builder().build();
        objectDTO = modelMapper.map(entity, FeedbackDTO.class);
        return objectDTO;
    }

    private Feedback convertDtoToEntity(FeedbackDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        Feedback entity = Feedback.builder().build();
        entity = modelMapper.map(objectDTO, Feedback.class);
        return entity;
    }

    public FeedbackDTO getById(Integer id) {
        Feedback feedback = feedbackDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(feedback);
    }
    public List<FeedbackDTO> getAll() {
        List<Feedback> all = feedbackDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        feedbackDAOImpl.deleteById(id);
    }
    public FeedbackDTO createDto(FeedbackDTO clientDTO) {
        Feedback feedback = convertDtoToEntity(clientDTO);
        Feedback save = feedbackDAOImpl.save(feedback);
        return convertEntityToDto(save);
    }
    public FeedbackDTO updateDto(Integer id, FeedbackDTO feedbackDTO) {
        feedbackDAOImpl.findById(id).orElseThrow();
        Feedback feedback = convertDtoToEntity(feedbackDTO);
        feedback.setClientId(id);
        Feedback save = feedbackDAOImpl.save(feedback);
        return convertEntityToDto(save);
    }
}
