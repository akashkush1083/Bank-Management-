package com.bank.management.UserService;

import com.bank.management.User.User;
import com.bank.management.UserRepository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;
@Component
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TransactionService transactionService;

    public String createNewUserORSaveUser(User user){
        userRepository.save(user);
        return "new user created";
    }

    public Optional<User> getUserDetail(String accountNumber){
        return userRepository.findByAccountNumber(accountNumber);
    }

//    public boolean deleteUserAccount(User user){
//        String accountNumber=user.getAccountNumber();
//        userRepository.deleteById(accountNumber);
//    return true;
//    }

    public int seeBalance(String accountNumber){
        Optional<User>  user=userRepository.findByAccountNumber(accountNumber);
        return user.get().getBalance();

    }

    public String depositeMoney(String accountNumber,int money){
        Optional<User> user=userRepository.findByAccountNumber(accountNumber);
        if(user.isEmpty()){
            return "User not found!";
        }
        User u=user.get();
        int currentBalance=u.getBalance()+money;
        String transaction_detail=money+"rs is credited to your account and your current balance is "+currentBalance;
        u.setBalance(currentBalance);
        userRepository.save(u);
        transactionService.saveDepositeMoneyTransaction(money,accountNumber,currentBalance);
        return transaction_detail;

    }

    public String sendMoney(String accountNumber,String receiverNumber,int money){
    int sender_balance=seeBalance(accountNumber);

    if(sender_balance<money){
        return "You don't have sufficient balance!";
    }
    Optional<User> sender=userRepository.findByAccountNumber(accountNumber);
    Optional<User> receiver=userRepository.findByAccountNumber(receiverNumber);
    if(receiver.isEmpty()){
        return "Receiver account number is invalid";
    }
    User s=sender.get();
    User r=receiver.get();
    int current_balance_sender=s.getBalance()-money;
    s.setBalance(current_balance_sender);
    userRepository.save(s);
    int current_balance_receiver=r.getBalance()+money;
    r.setBalance(current_balance_receiver);
    userRepository.save(r);
//    String transaction_detail_of_sender=money+"rs is deducted from your account and your current balance is "+current_balance_sender;
//    String transaction_detail_of_receiver=money+"rs is credited to your account and your current balance is "+current_balance_receiver;
    transactionService.saveSendMoneyTransaction(accountNumber,receiverNumber,money,current_balance_sender,current_balance_receiver);
        return "transaction succsefull";
    }

//    public Optional<User> loginverification(String accountNumber){
//        return userRepository.findByAccountNumber(accountNumber);
//    }
}
