package org.example.service;

import org.example.DAO.Impl.RewardDAOImpl;
import org.example.DAO.dto.RewardDTO;
import org.example.model.Reward;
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
public class RewardServiceTest {

    @InjectMocks
    RewardService rewardService;
    @Mock
    RewardDAOImpl rewardDAOImpl;
    @Mock
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        rewardService = new RewardService();
    }

    @Test
    void testGetById() {
        Reward entity= new Reward();
        RewardDTO dto = new RewardDTO();
        Mockito.when(rewardDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, RewardDTO.class)).thenReturn(dto);
        RewardDTO byId = rewardService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        Reward entity = new Reward();
        RewardDTO dto = new RewardDTO();
        Mockito.when(rewardDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, RewardDTO.class)).thenReturn(dto);

        List<RewardDTO> all = rewardService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        rewardService.deleteById(Mockito.anyInt());
        Mockito.verify(rewardDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        Reward entity = new Reward();
        RewardDTO dto = new RewardDTO();

        Mockito.when(modelMapper.map(dto, Reward.class)).thenReturn(entity);
        Mockito.when(rewardDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, RewardDTO.class)).thenReturn(dto);

        RewardDTO result = rewardService.createDto(dto);
        Assertions.assertNotNull(result);
    }

    @Test
    void testUpdateDto() {
        Reward entity = new Reward();
        RewardDTO dto = new RewardDTO();
        Mockito.when(rewardDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Reward.class)).thenReturn(entity);
        Mockito.when(rewardDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, RewardDTO.class)).thenReturn(dto);

        RewardDTO result = rewardService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
