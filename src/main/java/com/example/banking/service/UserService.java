package com.example.banking.service;

import com.example.banking.dto.UserRegistrationDTO;
import com.example.banking.model.UserInfo;

public interface  UserService {
	UserInfo register(UserRegistrationDTO dto);
}
