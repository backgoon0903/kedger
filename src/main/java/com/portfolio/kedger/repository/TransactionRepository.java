package com.portfolio.kedger.repository;

import com.portfolio.kedger.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
