package com.budgetops.backend.service;

import java.util.List;
import com.budgetops.backend.entity.Transaction;

public interface TransactionService {
    Transaction createTransaction(Transaction transaction);
    List<Transaction> getAllTransactions();
    Transaction getTransactionById(Long id);
    Double getTotalIncome();
    Double getTotalExpenses();
    Transaction updateTransaction(Long id, Transaction transaction);
    void deleteTransaction(Long id);
}