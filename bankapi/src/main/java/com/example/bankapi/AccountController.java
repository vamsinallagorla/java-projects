package com.example.bankapi;

import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {
    private final JdbcTemplate jdbc;

    public AccountController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/accounts/{accNo}")
    public List<Map<String, Object>> get(@PathVariable("accNo") int accNo) {
        return jdbc.queryForList("SELECT * FROM account WHERE acc_no = ?", accNo);
    }
    @GetMapping("/accounts")
    public List<Map<String,Object>> getAll(){
        return jdbc.queryForList("select *from account");
    }
    @Transactional
    @PostMapping("/accounts/{accNo}/deposit")
    public String deposit(@PathVariable("accNo") int accNo,@RequestParam("amount") double amount){
        if(amount<=0){
           return "invalid Amount"; 
        }
        int rows=jdbc.update("UPDATE account set balance=balance+? where acc_no=?",amount,accNo);
        if(rows==0){
            return "Account not found";
        }
        jdbc.update("INSERT INTO history(accNo,type,amount) values(?,?,?)",accNo,"DEPOSIT",amount);
        return "deposit Successful";
    }
    @Transactional
    @PostMapping("/accounts/{accNo}/withdraw")
    public String withdraw(@PathVariable("accNo") int accNo,@RequestParam("amount") double amount){
        if(amount<=0){
            return "Invalid Amount";
        }
        int rows=jdbc.update("UPDATE account set balance=balance-? where acc_no=? AND balance>=?",amount,accNo,amount);
        if(rows==0){
            return "Account not found or insufficient balance";
        }
        jdbc.update("INSERT INTO history(accNo,type,amount)values(?,?,?)",accNo,"WITHDRAW",amount);
        return "Withdraw Successful";
    }
    @Transactional
    @PostMapping("/accounts/{accNo}/transfer")
    public String transfer(@PathVariable("accNo")int accNo,@RequestParam("to") int toAccNo,@RequestParam("amount")double amount ){
        if(amount<=0 || toAccNo==accNo){
            return "Invalid Amount or Details";
        }
        int debit=jdbc.update("UPDATE account set balance=balance-? where acc_no=? AND balance>=?",amount,accNo,amount);
        if(debit==0){
            return "Account not foundor Insufficient Balance";
        }
        int credit=jdbc.update("UPDATE account set balance=balance+? where acc_no=?",amount,toAccNo);
        if(credit==0){
            throw new IllegalArgumentException("Reciever Not found");
        }
        jdbc.update("INSERT INTO history(accNo,type,amount) values(?,?,?)",accNo,"TRANSFER_OUT",amount);
        jdbc.update("INSERT INTO history(accNo,type,amount) values(?,?,?)",toAccNo,"TRANSFER_IN",amount);
        return "Transfer Successful";
    }
    @GetMapping("/accounts/{accNo}/history")
    public List<Map<String,Object>> history(@PathVariable("accNo")int accNo){
        return jdbc.queryForList("select *from history where accNo=? order by id desc",accNo);
    }

    @PostMapping("/accounts")
    public String createAccount(@RequestParam("accNo") int accNo,
                                @RequestParam("owner" )String owner,
                                @RequestParam("balance") double balance){
        if(balance<0){
            return "invalid balance";
        }
        try{
            jdbc.update("INSERT INTO account values(?,?,?)",accNo,owner,balance);
        }
        catch(org.springframework.dao.DuplicateKeyException e){
            return "Account already exists";
        }
        return "Account Created";
        
    }
    @DeleteMapping("/accounts/{accNo}")
    public String deleteAccount(@PathVariable("accNo")int accNo){
        int rows=jdbc.update("delete from account where acc_no=?",accNo);
        if(rows==0){
            return "account not find";
        }
        return "Account deleted";
    }
}