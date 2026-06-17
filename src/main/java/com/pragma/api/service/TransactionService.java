package com.pragma.api.service;

import com.pragma.api.dto.TransactionDTO;
import com.pragma.api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<TransactionDTO> getAllTransactions() {
        // Implementación
        return null;
    }

    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        // Implementación
        return null;
    }

    public TransactionDTO updateTransaction(Long id, TransactionDTO transactionDTO) {
        // Implementación
        return null;
    }

    public void deleteTransaction(Long id) {
        // Implementación
    }
}