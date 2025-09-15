package com.sonuit.demo;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
@Entity  //to represent the class as a Entity
public class Account {
	private String holderName;
	private String accBranch;
	@EmbeddedId  //to represent whatever the variable available in the class all are primary key in the table
				//if you have single column as PK then use @Id and for more than one PK in the table then use @EmbeddedId annotation
	private AccountPK accountPk;
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public String getAccBranch() {
		return accBranch;
	}
	public void setAccBranch(String accBranch) {
		this.accBranch = accBranch;
	}
	public AccountPK getAccountPk() {
		return accountPk;
	}
	public void setAccountPk(AccountPK accountPk) {
		this.accountPk = accountPk;
	}
	@Override
	public String toString() {
		return "Account [holderName=" + holderName + ", accBranch=" + accBranch + ", accountPk=" + accountPk + "]";
	}
	
}
