package com.bank.management.UserController;

import com.bank.management.User.TransactionHistory;
import com.bank.management.UserService.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/transactionHistory")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;
    //this function is used to send the list of transaction of the account number
    @GetMapping("/transaction/{accountNumber}")
    public List<TransactionHistory> getTransactionHistory(@PathVariable String accountNumber){
    return transactionService.getTransactionList(accountNumber);
    }
}
