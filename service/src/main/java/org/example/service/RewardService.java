package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.RewardDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.ProductDTO;
import org.example.DAO.dto.RewardClaimDTO;
import org.example.DAO.dto.RewardDTO;
import org.example.model.CartItem;
import org.example.model.Product;
import org.example.model.Reward;
import org.example.model.RewardClaim;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
        RewardDTO objectDTO = RewardDTO.builder().build();
        objectDTO = modelMapper.map(entity, RewardDTO.class);
        return objectDTO;
    }

    private Reward convertDtoToEntity(RewardDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        Reward entity = Reward.builder().build();
        entity = modelMapper.map(objectDTO, Reward.class);
        return entity;
    }

    public RewardDTO getById(Integer id) {
        Reward reward = rewardDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(reward);
    }
    public List<RewardDTO> getAll() {
        List<Reward> all = rewardDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        rewardDAOImpl.deleteById(id);
    }
    public RewardDTO createDto(RewardDTO rewardDTO) {
        Reward reward = convertDtoToEntity(rewardDTO);
        Reward save = rewardDAOImpl.save(reward);
        return convertEntityToDto(save);
    }
    public RewardDTO updateDto(Integer id, RewardDTO rewardDTO) {
        rewardDAOImpl.findById(id).orElseThrow();
        Reward reward = convertDtoToEntity(rewardDTO);
        reward.setRewardId(id);
        Reward save = rewardDAOImpl.save(reward);
        return convertEntityToDto(save);
    }

}
