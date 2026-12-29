package com.example.bankapi;

import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {
    private final JdbcTemplate jdbc; 
    private final AccountService service;

    public AccountController(JdbcTemplate jdbc,AccountService service) {
        this.jdbc = jdbc;
        this.service=service;
    }

    @GetMapping("/accounts/{accNo}")
    public List<Map<String, Object>> get(@PathVariable("accNo") int accNo) {
        return service.getById(accNo);
    }
    @GetMapping("/accounts")
    public List<Map<String,Object>> getAll(){
        return service.getAll();
    }
    
    @PostMapping("/accounts/{accNo}/deposit")
    public String deposit(@PathVariable("accNo") int accNo,@RequestParam("amount") double amount){
        return service.deposit(accNo,amount);
    }
    
    @PostMapping("/accounts/{accNo}/withdraw")
    public String withdraw(@PathVariable("accNo") int accNo,@RequestParam("amount") double amount){
        return service.withdraw(accNo,amount);
    }
    
    @PostMapping("/accounts/{accNo}/transfer")
    public String transfer(@PathVariable("accNo")int accNo,@RequestParam("to") int toAccNo,@RequestParam("amount")double amount ){
        return service.transfer(accNo,toAccNo,amount);
    }
    
    @GetMapping("/accounts/{accNo}/history")
    public List<Map<String,Object>> history(@PathVariable("accNo")int accNo){
        return service.history(accNo);
    }

    @PostMapping("/accounts")
    public String createAccount(@RequestParam("accNo") int accNo,
                                @RequestParam("owner" )String owner,
                                @RequestParam("balance") double balance){
        return service.createAccount(accNo,owner,balance);
        
    }
    @DeleteMapping("/accounts/{accNo}")
    public String deleteAccount(@PathVariable("accNo")int accNo){
        return service.deleteAccount(accNo);
    }
    @PutMapping("/accounts/{accNo}")
        public String updateOwner(@PathVariable("accNo")int accNo,@RequestParam("owner")String owner){
            return service.updateOwner(accNo,owner);
        }
    
}