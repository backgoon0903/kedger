package com.portfolio.kedger.service;

import com.portfolio.kedger.domain.Transaction;
import com.portfolio.kedger.dto.TransactionRequest;
import com.portfolio.kedger.dto.TransactionResponse;
import com.portfolio.kedger.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    // 전체 조회
    public List<TransactionResponse> getTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(TransactionResponse::new)
                .toList();
    }

    // 단건 조회
    public TransactionResponse getTransaction(Long id) {
        Transaction transaction = transactionRepository.findById(id).orElseThrow();
        return new TransactionResponse(transaction);
    }

    // 생성
    public TransactionResponse createTransaction(TransactionRequest request) {
        Transaction transaction = transactionRepository.save(request.toEntity());
        return new TransactionResponse(transaction);
    }

    // 수정
    public TransactionResponse updateTransaction(Long id, TransactionRequest request) {
        Transaction transaction = transactionRepository.findById(id).orElseThrow();
        transaction.setType(request.getType());
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setMemo(request.getMemo());
        transaction.setDate(request.getDate());
        return new TransactionResponse(transactionRepository.save(transaction));
    }

    // 삭제
    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }
}