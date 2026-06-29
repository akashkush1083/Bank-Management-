package com.bank.management.UserRepository;

import com.bank.management.User.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public interface UserRepository extends MongoRepository<User,String > {
    Optional<User> findByAccountNumber(String accountNumber);
}
