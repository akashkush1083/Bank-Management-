package com.bank.management.UserService;

import com.bank.management.User.TransactionHistory;
import com.bank.management.UserRepository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Component
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    //both account transaction will save here while doing 'send money'
    public void saveSendMoneyTransaction(String senderAccountNumber,String receiverAccountNumber,int amount,int currentBalanceOfSender,int currentBalanceOfReceiver){
        TransactionHistory r=new TransactionHistory();
        TransactionHistory s=new TransactionHistory();

        String maskedReceiver = "XXXX" + receiverAccountNumber.substring(receiverAccountNumber.length() - 4);
        String maskedSender = "XXXX" + senderAccountNumber.substring(senderAccountNumber.length() - 4);

        String senderMessage = "₹" + amount + " has been debited from your account to A/c "
                + maskedReceiver + ". Your current balance is ₹" + currentBalanceOfSender;

        String receiverMessage = "₹" + amount + " has been credited to your account from A/c "
                + maskedSender + ". Your current balance is ₹" + currentBalanceOfReceiver;
        r.setTransactionDescription(receiverMessage);
        s.setTransactionDescription(senderMessage);
        r.setDate(LocalDateTime.now());
        s.setDate(LocalDateTime.now());
        r.setTransactionAmount(String.valueOf(amount));
        s.setTransactionAmount(String.valueOf(amount));
        r.setBalanceAfter(String.valueOf(currentBalanceOfReceiver));
        s.setBalanceAfter(String.valueOf(currentBalanceOfSender));
        r.setTAccountNumber(receiverAccountNumber);
        s.setTAccountNumber(senderAccountNumber);
        r.setTAccountType("Credited");
        s.setTAccountType("Debit");
        transactionRepository.save(r);
        transactionRepository.save(s);
    }

    public  void saveDepositeMoneyTransaction(int amount ,String accountNumber,int currentBalanceOfSender){
     TransactionHistory depositer=new TransactionHistory();
        String senderMessage = "₹" + amount + " has been deposited to your account. Your current balance is ₹" + currentBalanceOfSender;

        depositer.setTransactionDescription(senderMessage);
        depositer.setDate(LocalDateTime.now());
        depositer.setTransactionAmount(String.valueOf(amount));
        depositer.setBalanceAfter(String.valueOf(currentBalanceOfSender));
        depositer.setTAccountNumber(accountNumber);
        depositer.setTAccountType("Deposited");
        transactionRepository.save(depositer);

    }

    public List<TransactionHistory> getTransactionList(String accountNumber){
        return transactionRepository.findBytAccountNumber(accountNumber);

    }
}
//private String Tid; done
//private String date; done
//private String TransactionDescription; done
//private String TaccountNumber; done
//private String TaccountType; done
//private String balanceAfter; done
//private String transactionAmount; done