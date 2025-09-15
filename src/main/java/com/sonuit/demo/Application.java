package com.sonuit.demo;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		AccountRepository accountrepo = context.getBean(AccountRepository.class);
		AccountPK pk = new AccountPK();
//		pk.setAccId(1);
//		pk.setAccType("savings");
//		pk.setAccNo(435346l);
		pk.setAccId(2);
		pk.setAccType("Current");
		pk.setAccNo(721659l);
		
		Account ac = new Account();
		ac.setHolderName("Sonu");
		ac.setAccBranch("KDP");
		ac.setAccountPk(pk);
		accountrepo.save(ac);
		Optional <Account> data = accountrepo.findById(pk);
		System.out.println(data.get());
	}
//retrieve records with multiple primary keys
}
