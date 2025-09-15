package com.sonuit.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, AccountPK> {
												//Entity class name   //primary key class name bcz all the PK present in this class
}
