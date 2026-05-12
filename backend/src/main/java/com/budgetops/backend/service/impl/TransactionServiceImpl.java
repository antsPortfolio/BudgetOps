package com.budgetops.backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.budgetops.backend.entity.Transaction;
import com.budgetops.backend.entity.enums.TransactionType;
import com.budgetops.backend.repository.TransactionRepository;
import com.budgetops.backend.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(final TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction createTransaction(final Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public Transaction getTransactionById(final Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id " + id));
    }
    
    @Override
    public Double getTotalIncome(){
    	Double total = 0.0;

        List<Transaction> transactions = transactionRepository.findAll();

        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.INCOME) {
                total += transaction.getAmount();
            }
        }

        return total;
    }
    
    @Override
    public Double getTotalExpenses(){
    	Double total = 0.0;

        List<Transaction> transactions = transactionRepository.findAll();

        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.EXPENSE) {
                total += transaction.getAmount();
            }
        }

        return total;
    }
    
    @Override
    public Transaction updateTransaction(final Long id, final Transaction updatedTransaction) {
        Transaction existingTransaction = getTransactionById(id);

        existingTransaction.setType(updatedTransaction.getType());
        existingTransaction.setAmount(updatedTransaction.getAmount());
        existingTransaction.setCategory(updatedTransaction.getCategory());
        existingTransaction.setDescription(updatedTransaction.getDescription());
        existingTransaction.setDate(updatedTransaction.getDate());
        existingTransaction.setSpendingType(updatedTransaction.getSpendingType());

        return transactionRepository.save(existingTransaction);
    }

    @Override
    public void deleteTransaction(final Long id) {
        Transaction existingTransaction = getTransactionById(id);
        transactionRepository.delete(existingTransaction);
    }

}