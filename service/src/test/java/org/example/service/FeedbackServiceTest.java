package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.FeedbackDAOImpl;
import org.example.DAO.dto.FeedbackDTO;
import org.example.model.Feedback;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return modelMapper.map(entity, FeedbackDTO.class);
    }

    private Feedback convertDtoToEntity(FeedbackDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(objectDTO, Feedback.class);
    }

    public FeedbackDTO getById(Integer id) {
        Feedback feedback = feedbackDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(feedback);
    }
    public List<FeedbackDTO> getAll() {
        List<Feedback> all = feedbackDAOImpl.findAll();
        return all.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }
    @Transactional
    public void deleteById(Integer id) {
        feedbackDAOImpl.deleteById(id);
    }

    @Transactional
    public FeedbackDTO createDto(FeedbackDTO clientDTO) {
        Feedback feedback = convertDtoToEntity(clientDTO);
        Feedback save = feedbackDAOImpl.save(feedback);
        return convertEntityToDto(save);
    }

    @Transactional
    public FeedbackDTO updateDto(Integer id, FeedbackDTO feedbackDTO) {
        feedbackDAOImpl.findById(id).orElseThrow();
        Feedback feedback = convertDtoToEntity(feedbackDTO);
        feedback.setClientId(id);
        Feedback save = feedbackDAOImpl.save(feedback);
        return convertEntityToDto(save);
    }
}
