package com.example.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.banking.model.UserInfo;

public interface UserRepository extends JpaRepository<UserInfo, Long>{

}
