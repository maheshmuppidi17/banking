package com.example.banking.client;

//import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.banking.dto.EmployeeDTO;

//@FeignClient(name = "employee-service", url = "http://localhost:8081")
public interface EmployeeClient {
	  @GetMapping("/employees/{id}")
	    EmployeeDTO getById(@PathVariable("id") Long id);

}
