package org.example.service;

import org.example.DAO.Impl.TransactionDAOImpl;
import org.example.DAO.dto.TransactionDTO;
import org.example.model.Transaction;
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
public class TransactionServiceTest {
    @InjectMocks
    TransactionService transactionService;
    @Mock
    TransactionDAOImpl transactionDAOImpl;
    @Spy
    ModelMapper modelMapper;

    @BeforeAll
    void setUp(){
        transactionService = new TransactionService();
    }

    @Test
    void testGetById() {
        Transaction entity= new Transaction();
        TransactionDTO dto = new TransactionDTO();
        Mockito.when(transactionDAOImpl.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(entity, TransactionDTO.class)).thenReturn(dto);
        TransactionDTO byId = transactionService.getById(Mockito.anyInt());
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        Transaction entity = new Transaction();
        TransactionDTO dto = new TransactionDTO();
        Mockito.when(transactionDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, TransactionDTO.class)).thenReturn(dto);

        List<TransactionDTO> all = transactionService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        transactionService.deleteById(Mockito.anyInt());
        Mockito.verify(transactionDAOImpl).deleteById(Mockito.anyInt());
    }

    @Test
    void testCreateDto() {
        Transaction entity = new Transaction();
        TransactionDTO dto = new TransactionDTO();
        Mockito.when(transactionDAOImpl.findAll()).thenReturn(List.of(entity));
        Mockito.when(modelMapper.map(entity, TransactionDTO.class)).thenReturn(dto);

        List<TransactionDTO> all = transactionService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testUpdateDto() {
        Transaction entity = new Transaction();
        TransactionDTO dto = new TransactionDTO();
        Mockito.when(transactionDAOImpl.findById(1)).thenReturn(Optional.of(entity));
        Mockito.when(modelMapper.map(dto, Transaction.class)).thenReturn(entity);
        Mockito.when(transactionDAOImpl.save(entity)).thenReturn(entity);
        Mockito.when(modelMapper.map(entity, TransactionDTO.class)).thenReturn(dto);

        TransactionDTO result = transactionService.updateDto(Mockito.anyInt(), dto);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto, result);
    }
}
