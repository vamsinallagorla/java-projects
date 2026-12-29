package com.example.bankapi;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AccountService {
    private final AccountRepository repo;

    public AccountService(AccountRepository repo){
        this.repo=repo;
    }
    public List<Map<String,Object>> getAll(){
        return repo.findAll();
    }
    public List<Map<String,Object>> getById(int accNo){
        return repo.findById(accNo);
    }
    @Transactional
    public String deposit(int accNo,double amount){
        if(amount<=0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid amount");
        }
        if(repo.addBalance(accNo,amount)==0){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found");
        }
        repo.addHistory(accNo,"DEPOSIT",amount);
        return "Deposit Successfull";
    }
    @Transactional
    public String withdraw(int accNo,double amount){
        if(amount<=0){
           throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid amount");
        }
        if(repo.subtractBalance(accNo,amount)==0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Account not found or insufficient balance");
        }
        repo.addHistory(accNo,"WITHDRAW",amount);
        return "Withdraw Successful";
    }
    @Transactional
    public String transfer(int accNo,int toAccNo,double amount){
        if(amount<=0 ||toAccNo==accNo){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Amount or details");
        }
        if(repo.subtractBalance(accNo,amount)==0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Account not found or Insufficient balance");
        }
        if(repo.addBalance(toAccNo,amount)==0){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Reciever not found");
        }
        repo.addHistory( accNo,"TRANSFER_OUT",amount);
        repo.addHistory(toAccNo,"TRANSFER_IN",amount);
        return "Transfer Successful";
    }
    public List<Map<String,Object>> history(int accNo){
        return repo.getHistory(accNo);
    }
    public String createAccount(int accNo,String owner,double balance){
        if(balance<0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid balance");
        }
        try{
            repo.createAccount(accNo,owner,balance);
        }
        catch(org.springframework.dao.DuplicateKeyException e){
           throw new ResponseStatusException(HttpStatus.CONFLICT, "Account already exists");
        }
        return "Account created";
    }
    
    public String deleteAccount(int accNo){
        if(repo.deleteAccount(accNo)==0){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found");
        }
        
        return "Account Successfully deleted";
    }
    public String updateOwner(int accNo,String owner){
        if(owner.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required");
        }
        if(repo.updateOwner(accNo,owner)==0){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found");
        }
        return "Name updated";
    }
}
