package com.sonuit.demo;
import java.io.Serializable;
import jakarta.persistence.Embeddable;
//Composite PrimaryKey
@Embeddable  //to represent the class is only having PK or more than one PK of our table
public class AccountPK implements Serializable{ //when the class have more than PK thats composite key which must implements Serializable 
	private Integer accId;
	private String accType;
	private Long accNo;
	public Integer getAccId() {
		return accId;
	}
	public void setAccId(Integer accId) {
		this.accId = accId;
	}
	public String getAccType() {
		return accType;
	}
	public void setAccType(String accType) {
		this.accType = accType;
	}
	public Long getAccNo() {
		return accNo;
	}
	public void setAccNo(Long accNo) {
		this.accNo = accNo;
	}
	@Override
	public String toString() {
		return "AccountPK [accId=" + accId + ", accType=" + accType + ", accNo=" + accNo + "]";
	}
	
}
