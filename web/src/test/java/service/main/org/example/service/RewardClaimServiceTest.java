package service.main.org.example.service;

import org.example.BootStarter;

import org.example.DAO.Impl.ClientDAOImpl;
import org.example.DAO.Impl.RewardClaimDAOImpl;
import org.example.DAO.Impl.RewardDAOImpl;
import org.example.DAO.dto.*;
import org.example.service.ClientService;
import org.example.service.RewardClaimService;
import org.example.service.RewardService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@SpringBootTest(classes = BootStarter.class)
@Transactional
public class RewardClaimServiceTest {

    @Autowired
    private RewardClaimService rewardClaimService;
    @Autowired
    private RewardService rewardService;
    @Autowired
    private ClientService clientService;

    RewardClaimDTO rewardClaimDTO;
    RewardDTO rewardDTO;
    ClientDTO clientDTO;

    @Autowired
    ClientDAOImpl clientDAO;
    @Autowired
    RewardDAOImpl rewardDAO;
    @Autowired
    RewardClaimDAOImpl rewardClaimDAO;

    @BeforeEach
    void setUp() {
        rewardDTO = RewardDTO.builder()
                .rewardId(1)
                .rewardDescription("empty")
                .build();

        clientDTO = ClientDTO.builder()
                .clientId(1)
                .clientAddress("address")
                .clientFirstName("name")
                .clientLastName("surname")
                .clientPassword("password")
                .clientMail("mail").
                clientPoints(0)
                .build();
        rewardClaimDTO = RewardClaimDTO.builder()
                .rewardClaimId(1)
                .rewardId(1)
                .clientId(1)
                .rewardClaimDate(Date.valueOf(LocalDate.now()))
                .build();

        clientService.createDto(clientDTO);
        rewardService.createDto(rewardDTO);
        rewardClaimService.createDto(rewardClaimDTO);
    }
    @AfterEach
    void cleanUp() {
        rewardClaimDAO.deleteAll();
        rewardDAO.deleteAll();
        clientDAO.deleteAll();
    }

    @Test
    void testDeleteById() {
        rewardClaimService.deleteById(1);
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            rewardClaimService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        Assertions.assertNotNull(rewardClaimService.createDto(rewardClaimDTO));
    }

    @Test
    void testUpdateDto() {
        clientDTO = ClientDTO.builder()
                .clientId(2)
                .clientAddress("qwerty")
                .clientPassword("123456")
                .clientMail("1234")
                .clientLastName("12334")
                .clientFirstName("1234")
                .clientPoints(0)
                .build();
        rewardDTO = RewardDTO.builder()
                .rewardId(2)
                .RewardPointsRequired(100)
                .RewardPointsRequired(100)
                .rewardDescription("qwerty")
                .build();

        rewardClaimDTO = RewardClaimDTO.builder()
                .rewardClaimId(2)
                .rewardId(2)
                .rewardClaimDate(Date.valueOf(LocalDate.now()))
                .clientId(2)
                .build();

        clientService.createDto(clientDTO);
        rewardService.createDto(rewardDTO);
        rewardClaimService.createDto(rewardClaimDTO);

        RewardClaimDTO result = rewardClaimService.updateDto(1, rewardClaimDTO);
        Assertions.assertNotNull(result);
    }

    @Test
    void testGetById() {
        var byId = rewardClaimService.getById(1);

        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll(){
        List<RewardClaimDTO> all = rewardClaimService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }
}
