package com.portfolio.kedger.dto;

import com.portfolio.kedger.domain.Transaction;
import com.portfolio.kedger.domain.TransactionType;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class TransactionRequest {

    private TransactionType type;
    private Long amount;
    private String category;
    private String memo;
    private LocalDate date;

    //DTO -> Entity 변환
    public Transaction toEntity(){
        Transaction transaction = new Transaction();
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setCategory(category);
        transaction.setMemo(memo);
        transaction.setDate(date);
        return transaction;
    }
}
