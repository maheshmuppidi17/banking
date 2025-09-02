package com.example.banking.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.banking.client.EmployeeClient;
import com.example.banking.dto.EmployeeDTO;
import com.example.banking.dto.UserRegistrationDTO;
import com.example.banking.model.Account;
import com.example.banking.model.UserInfo;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.UserRepository;
import com.example.banking.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private AccountRepository accountRepo;
    

    @Override
    public UserInfo register(UserRegistrationDTO dto) {
        UserInfo user = new UserInfo();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());

        UserInfo savedUser = userRepo.save(user);

        Account account = new Account();
        account.setAccountNumber(generateAccountNumber());
        account.setBalance(10000.0);
        account.setUser(savedUser);
        user.setAccount(account); 
        accountRepo.save(account);

        return savedUser;
    }

    private String generateAccountNumber() {
        return String.valueOf((long)(Math.random() * 1_000_000_0000L)); // 10-digit
    }
}
