package com.banking.bank.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.bank.Entity.Account;
import com.banking.bank.Repository.AccountRepository;

@Service
public class AccountService {
	
	@Autowired
	private AccountRepository accountRepo;
	
	public Account createAccount(Account account) {
		return accountRepo.save(account);
	}
	public Account getAccountById(Long id) {
		return accountRepo.findById(id).orElseThrow(()->new RuntimeException("Account Not Found with Id"+ id));
	}
	public List<Account> getAllAccounts(){
		return accountRepo.findAll();
	}
	public Account deposit(Long id,double amount) {
		Account account=getAccountById(id);
		account.setBalance(account.getBalance()+amount);
		return accountRepo.save(account);
	}
	public Account withdraw(Long id,double amount) {
		Account account=getAccountById(id);
		if(account.getBalance()<amount) {
			throw new RuntimeException("Insufficient Funds!");
		}
		account.setBalance(account.getBalance()-amount);
		return accountRepo.save(account);
	}

}
