package org.example.service;

import org.example.DAO.Impl.RewardClaimDAOImpl;
import org.example.DAO.dto.RewardClaimDTO;
import org.example.model.RewardClaim;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class RewardClaimServiceTest {
    @InjectMocks
    RewardClaimService rewardClaimService;
    @Mock
    RewardClaimDAOImpl rewardClaimDAOImpl;
    @Mock
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        rewardClaimService = new RewardClaimService();
    }

    @Test
    void testGetById() {
        RewardClaim entity= new RewardClaim();
        RewardClaimDTO dto = new RewardClaimDTO();
        Mockito.when(rewardClaimDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, RewardClaimDTO.class)).thenReturn(dto);
        RewardClaimDTO byId = rewardClaimService.getById(Mockito.anyInt());
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        RewardClaim entity = new RewardClaim();
        RewardClaimDTO dto = new RewardClaimDTO();
        Mockito.when(rewardClaimDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, RewardClaimDTO.class)).thenReturn(dto);

        List<RewardClaimDTO> all = rewardClaimService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        rewardClaimService.deleteById(Mockito.anyInt());
        Mockito.verify(rewardClaimDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        RewardClaim entity = new RewardClaim();
        RewardClaimDTO dto = new RewardClaimDTO();

        Mockito.when(modelMapper.map(dto, RewardClaim.class)).thenReturn(entity);
        Mockito.when(rewardClaimDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, RewardClaimDTO.class)).thenReturn(dto);

        RewardClaimDTO result = rewardClaimService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        RewardClaim entity = new RewardClaim();
        RewardClaimDTO dto = new RewardClaimDTO();
        Mockito.when(rewardClaimDAOImpl.findById(1)).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, RewardClaim.class)).thenReturn(entity);
        Mockito.when(rewardClaimDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, RewardClaimDTO.class)).thenReturn(dto);

        RewardClaimDTO result = rewardClaimService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
