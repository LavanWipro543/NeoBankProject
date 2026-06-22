package com.neobank.transaction.repository;

import com.neobank.transaction.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByFromAccount(String fromAccount);

    List<Transaction> findByToAccount(String toAccount);

    List<Transaction> findByEmailOrderByTimestampDesc(String email);


    List<Transaction> findByStatusOrderByTimestampDesc(String status);

}