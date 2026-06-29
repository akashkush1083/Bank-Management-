package com.bank.management.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "transaction")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionHistory {
    @Id
    private String Tid;
    private LocalDateTime date;
    private String TransactionDescription;
    private String tAccountNumber;
    private String tAccountType;
    private String balanceAfter;
    private String transactionAmount;
}
