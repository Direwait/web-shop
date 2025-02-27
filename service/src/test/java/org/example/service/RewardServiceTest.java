package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.RewardDAOImpl;
import org.example.DAO.dto.RewardDTO;
import org.example.model.Reward;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class RewardService {
    @Autowired
    private RewardDAOImpl rewardDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private RewardDTO convertEntityToDto(Reward entity){
        return modelMapper.map(entity, RewardDTO.class);
    }

    private Reward convertDtoToEntity(RewardDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(objectDTO, Reward.class);
    }

    public RewardDTO getById(Integer id) {
        Reward reward = rewardDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(reward);
    }

    public List<RewardDTO> getAll() {
        List<Reward> all = rewardDAOImpl.findAll();
        return all.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteById(Integer id) {
        rewardDAOImpl.deleteById(id);
    }

    @Transactional
    public RewardDTO createDto(RewardDTO rewardDTO) {
        Reward reward = convertDtoToEntity(rewardDTO);
        Reward save = rewardDAOImpl.save(reward);
        return convertEntityToDto(save);
    }

    @Transactional
    public RewardDTO updateDto(Integer id, RewardDTO rewardDTO) {
        rewardDAOImpl.findById(id).orElseThrow();
        Reward reward = convertDtoToEntity(rewardDTO);
        reward.setRewardId(id);
        Reward save = rewardDAOImpl.save(reward);
        return convertEntityToDto(save);
    }
}
