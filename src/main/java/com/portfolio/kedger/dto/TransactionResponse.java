package com.portfolio.kedger.dto;

import com.portfolio.kedger.domain.Transaction;
import com.portfolio.kedger.domain.TransactionType;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class TransactionResponse {

    private Long id;
    private TransactionType type;
    private Long amount;
    private String category;
    private String memo;
    private LocalDate date;

    //Entity -> DTO 변환
    public TransactionResponse(Transaction transaction){
        this.id = transaction.getId();
        this.type = transaction.getType();
        this.amount = transaction.getAmount();
        this.category = transaction.getCategory();
        this.memo = transaction.getMemo();
        this.date = transaction.getDate();
    }
}
