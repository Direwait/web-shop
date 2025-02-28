package org.example.service.integration;

import org.example.DAO.Impl.TransactionDAOImpl;
import org.example.DAO.dto.TransactionDTO;
import org.example.model.Transaction;
import org.example.service.TransactionService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.webservices.client.WebServiceClientTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@SpringBootTest
@Transactional // Откат транзакций после каждого теста
public class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private TransactionDAOImpl transactionDAOImpl;

    @Test
    void testGetById() {
        // Создание и сохранение транзакции
        Transaction transaction = new Transaction();
        transaction.setTransactionId(1); // Убедитесь, что ID уникален
        // Установите другие поля транзакции
        transactionDAOImpl.save(transaction);

        TransactionDTO byId = transactionService.getById(1);
        Assertions.assertNotNull(byId);
    }

    @Test
    void testGetAll() {
        // Создание и сохранение транзакции
        Transaction transaction = new Transaction();
        // Установите поля транзакции
        transactionDAOImpl.save(transaction);

        List<TransactionDTO> all = transactionService.getAll();
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void testDeleteById() {
        // Создание и сохранение транзакции
        Transaction transaction = new Transaction();
        transaction.setTransactionId(1); // Убедитесь, что ID уникален
        // Установите другие поля транзакции
        transactionDAOImpl.save(transaction);

        // Удаляем транзакцию
        transactionService.deleteById(1);

        // Проверяем, что транзакция была удалена
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            transactionService.getById(1);
        });
    }

    @Test
    void testCreateDto() {
        TransactionDTO transaction = new TransactionDTO();
        // Установите поля транзакции

        TransactionDTO createdDto = transactionService.createDto(transaction);

        Assertions.assertNotNull(createdDto);
    }

    @Test
    void testUpdateDto() {
        // Создание и сохранение транзакции
        Transaction transaction = new Transaction();
        transaction.setTransactionId(1); // Убедитесь, что ID уникален
        // Установите другие поля транзакции
        transactionDAOImpl.save(transaction);

        TransactionDTO dtoToUpdate = new TransactionDTO();
        // Установите поля dtoToUpdate

        TransactionDTO result = transactionService.updateDto(1, dtoToUpdate);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(dtoToUpdate, result);
    }
}
