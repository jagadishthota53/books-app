package com.rtf.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rtf.Entity.UserRegister;

@Repository
public interface UserRegisterRepo extends JpaRepository<UserRegister, Long> {
	
	public UserRegister findByEmail(String email);

}
