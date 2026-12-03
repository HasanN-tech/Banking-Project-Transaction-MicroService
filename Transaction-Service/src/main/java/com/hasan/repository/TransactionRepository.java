package com.hasan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hasan.entity.TransactionHistory;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionHistory, Long> {

	List<TransactionHistory> findByFromAccount(String fromAccount);

	List<TransactionHistory> findByToAccount(String toAccount);

	List<TransactionHistory> findByFromAccountOrToAccount(String accountNumber, String accountNumber2);

}