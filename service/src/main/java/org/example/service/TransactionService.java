package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.TransactionDAOImpl;
import org.example.DAO.dto.TransactionDTO;
import org.example.model.Transaction;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Service
public class TransactionService {
    @Autowired
    private TransactionDAOImpl transactionDAOImpl;

    @Autowired
    private ModelMapper modelMapper;

    private TransactionDTO convertEntityToDto(Transaction entity){
        return modelMapper.map(entity, TransactionDTO.class);
    }
    private Transaction convertDtoToEntity(TransactionDTO objectDTO) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(objectDTO, Transaction.class);
    }

    public TransactionDTO getById(Integer id) {
        Transaction transaction = transactionDAOImpl.findById(id).orElseThrow();
        return convertEntityToDto(transaction);
    }

    public List<TransactionDTO> getAll() {
        List<Transaction> all = transactionDAOImpl.findAll();
        return all.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteById(Integer id) {
        transactionDAOImpl.deleteById(id);
    }
    @Transactional
    public TransactionDTO createDto(TransactionDTO transactionDTO) {
        Transaction transaction = convertDtoToEntity(transactionDTO);
        Transaction save = transactionDAOImpl.save(transaction);
        return convertEntityToDto(save);
    }
    @Transactional
    public TransactionDTO updateDto(Integer id, TransactionDTO transactionDTO) {
        transactionDAOImpl.findById(id).orElseThrow();
        Transaction transaction = convertDtoToEntity(transactionDTO);
        transaction.setTransactionId(id);
        Transaction save = transactionDAOImpl.save(transaction);
        return convertEntityToDto(save);
    }
}
