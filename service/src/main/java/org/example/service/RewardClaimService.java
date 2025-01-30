package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.RewardClaimDAOImpl;
import org.example.DAO.dto.CartItemDTO;
import org.example.DAO.dto.ProductDTO;
import org.example.DAO.dto.RewardClaimDTO;
import org.example.DAO.dto.RewardDTO;
import org.example.model.CartItem;
import org.example.model.Product;
import org.example.model.RewardClaim;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class RewardClaimService {
    @Autowired
    private RewardClaimDAOImpl rewardClaimDAOImpl;
    @Autowired
    private ModelMapper modelMapper;

    private RewardClaimDTO convertEntityToDto(RewardClaim entity){
        RewardClaimDTO objectDTO = RewardClaimDTO.builder().build();
        objectDTO = modelMapper.map(entity, RewardClaimDTO.class);
        return objectDTO;
    }

    private RewardClaim convertDtoToEntity(RewardClaimDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        RewardClaim entity = RewardClaim.builder().build();
        entity = modelMapper.map(objectDTO, RewardClaim.class);
        return entity;
    }

    public RewardClaimDTO getById(Integer id) {
        RewardClaim rewardClaim = rewardClaimDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(rewardClaim);
    }
    public List<RewardClaimDTO> getAll() {
        List<RewardClaim> all = rewardClaimDAOImpl.findAll();
        return all.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }
    public void deleteById(Integer id) {
        rewardClaimDAOImpl.deleteById(id);
    }
    public RewardClaimDTO createDto(RewardClaimDTO rewardClaimDTO) {
        RewardClaim rewardClaim = convertDtoToEntity(rewardClaimDTO);
        RewardClaim save = rewardClaimDAOImpl.save(rewardClaim);
        return convertEntityToDto(save);
    }
    public RewardClaimDTO updateDto(Integer id, RewardClaimDTO rewardClaimDTO) {
        rewardClaimDAOImpl.findById(id).orElseThrow();
        RewardClaim rewardClaim = convertDtoToEntity(rewardClaimDTO);
        rewardClaim.setRewardClaimId(id);
        RewardClaim save = rewardClaimDAOImpl.save(rewardClaim);
        return convertEntityToDto(save);
    }
}
