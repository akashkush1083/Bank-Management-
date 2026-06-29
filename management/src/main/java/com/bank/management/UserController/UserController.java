package com.bank.management.UserController;

import com.bank.management.User.User;
import com.bank.management.UserService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/bank")
public class UserController {

    @Autowired
    private UserService userService;

    //this function used to get a user detail
    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getUser(@PathVariable String accountNumber)
    {
        Optional<User> user=userService.getUserDetail(accountNumber);
        if(user.isEmpty()){
            return ResponseEntity.status(404).body("User not found");
        }
        return ResponseEntity.ok().body(user.get());

    }

    // this function used to create a new user
    @PostMapping("/user")
    public String createNewUser(@RequestBody User user){
        return userService.createNewUserORSaveUser(user);

    }

    //this function is used to send money to other account
    @PostMapping("/{accountNumber}/{receiverNumber}/{money}")
    public String sendMoney(@PathVariable String accountNumber,@PathVariable String receiverNumber,@PathVariable int money){

        return userService.sendMoney(accountNumber,receiverNumber,money);
    }

    //this function is used to see balance
    @GetMapping("/balance/{accountNumber}")
    public int seeBalance(@PathVariable String accountNumber){
        return userService.seeBalance(accountNumber);
    }

    //this function is used to deposite money to our account
    @PostMapping("/depositeMoney/{accountNumber}/{money}")
    public String depositeMoney(@PathVariable String accountNumber,@PathVariable int money){
        return userService.depositeMoney(accountNumber,money);
    }

    //this function is used to login the bank app
    @PostMapping("/login/{accountNumber}/{loginPin}")
    public ResponseEntity<?> loginVerification(@PathVariable String accountNumber,@PathVariable String loginPin){
        Optional<User> user=userService.getUserDetail(accountNumber);
        if(user.isEmpty()){
            return ResponseEntity.status(404).body("Login Id is invalid!");
        }
        User u=user.get();
        String pin=u.getLoginPin();
        if(loginPin.equals(pin)){
            return ResponseEntity.ok().body(u);
        }
        return ResponseEntity.status(404).body("Login pin is incorrect");
    }


}
