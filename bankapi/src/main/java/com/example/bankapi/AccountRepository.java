package com.example.bankapi;

import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AccountRepository {
    private final JdbcTemplate jdbc;

    public AccountRepository(JdbcTemplate jdbc){
        this.jdbc=jdbc;
    }
    public List<Map<String,Object>> findAll(){
        return jdbc.queryForList("select *from account");
    }
    public List<Map<String,Object>> findById(int accNo){
        return jdbc.queryForList("select *from account where acc_no=?",accNo);
    }
    public int addBalance(int accNo,double amount){
         return jdbc.update("update account set balance=balance+? where acc_no=?",amount,accNo);
    }
    public void addHistory(int accNo,String type,double amount){
        jdbc.update("insert into history (accNo,type,amount)values(?,?,?)",accNo,type,amount );
    }
    public int subtractBalance(int accNo,double amount){
        return jdbc.update("update account set balance=balance-? where acc_no=? and balance>=?",amount,accNo,amount);
    }
    public List<Map<String,Object>> getHistory(int accNo){
        return jdbc.queryForList("select *from history where accNo=? order by id desc",accNo);

    }
    public void createAccount(int accNo,String owner,double balance){
        jdbc.update("insert into account values(?,?,?)",accNo,owner,balance);
    }
    public int deleteAccount(int accNo){
        return jdbc.update("delete from account where acc_no=?",accNo);
    }
    public int updateOwner(int accNo,String owner){
        return jdbc.update("update account set owner=?where acc_no=? ",owner,accNo);
    }
}
