package com.budgetops.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.budgetops.backend.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}