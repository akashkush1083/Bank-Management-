package com.bank.management.UserRepository;

import com.bank.management.User.TransactionHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface TransactionRepository extends MongoRepository<TransactionHistory,String> {
    List<TransactionHistory> findBytAccountNumber(String tAccountNumber);
}
