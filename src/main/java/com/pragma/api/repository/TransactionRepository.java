package com.pragma.api.repository;

import com.pragma.api.dto.TransactionDTO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionRepository {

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