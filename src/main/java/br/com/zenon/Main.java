package br.com.zenon;

import br.com.zenon.fraud.entity.TransactionEntity;
import br.com.zenon.fraud.entity.TransactionEntity.CustomerEntity;
import br.com.zenon.fraud.enums.TransactionTypeEnum;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        var transacao1 = new TransactionEntity(
                1,
                TransactionTypeEnum.PAYMENT,
                new BigDecimal("9839.64"),
                new CustomerEntity("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")),
                new CustomerEntity("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")),
                false,
                false
        );

        var transacao2 = new TransactionEntity(
                743,
                TransactionTypeEnum.CASH_OUT,
                new BigDecimal("850002.52"),
                new CustomerEntity("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0")),
                new CustomerEntity("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")),
                true,
                false
        );

        IO.println(transacao1);
        IO.println(transacao2);
    }
}
