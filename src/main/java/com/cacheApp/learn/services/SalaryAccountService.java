package com.cacheApp.learn.services;

import com.cacheApp.learn.entities.Employee;
import com.cacheApp.learn.entities.SalaryAccount;

public interface SalaryAccountService {
    void createAccount(Employee employee);

    SalaryAccount incrementBalance(Long accountId);
}
