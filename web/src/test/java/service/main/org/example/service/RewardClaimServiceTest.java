package service.main.org.example.service;

import org.example.BootStarter;

import org.example.DAO.dto.ClientDTO;
import org.example.DAO.dto.RewardClaimDTO;
import org.example.DAO.dto.RewardDTO;
import org.example.service.ClientService;
import org.example.service.RewardClaimService;
import org.example.service.RewardService;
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
public class RewardClaimServiceTest {

    @Autowired
    private RewardClaimService rewardClaimService;
    @Autowired
    private RewardService rewardService;
    @Autowired
    private ClientService clientService;

    static RewardClaimDTO rewardClaimDTO;
    static RewardDTO rewardDTO;
    static ClientDTO clientDTO;

    @Test
    void testDeleteById() {
        rewardClaimService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            rewardClaimService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(rewardClaimDTO);
    }

    @Test
    void testUpdateDto() {
        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("qwerty")
                .clientPassword("123456")
                .clientMail("1234")
                .clientLastName("12334")
                .clientFirstName("1234")
                .clientPoints(0)
                .build();
        rewardDTO = RewardDTO.builder()
                .rewardId(1)
                .RewardPointsRequired(100)
                .RewardPointsRequired(100)
                .rewardDescription("qwerty")
                .build();

        rewardClaimDTO = RewardClaimDTO.builder()
                .rewardClaimId(1)
                .rewardId(1)
                .rewardClaimDate(Date.valueOf(LocalDate.now()))
                .clientId(1)
                .build();

        clientService.createDto(clientDTO);
        rewardService.createDto(rewardDTO);
        rewardClaimService.createDto(rewardClaimDTO);

        RewardClaimDTO result = rewardClaimService.updateDto(1, rewardClaimDTO);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(rewardClaimDTO, result);
    }
}
