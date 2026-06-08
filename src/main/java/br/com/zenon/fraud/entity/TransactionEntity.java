package br.com.zenon.fraud.entity;

import br.com.zenon.fraud.enums.TransactionTypeEnum;

import java.math.BigDecimal;

public record TransactionEntity(
        int step,
        TransactionTypeEnum type,
        BigDecimal amount,
        CustomerEntity origin,
        CustomerEntity destination,
        boolean fraud,
        boolean flaggedFraud) {

    public record CustomerEntity(
            String name,
            BigDecimal oldBalance,
            BigDecimal newBalance) {
    }
}
