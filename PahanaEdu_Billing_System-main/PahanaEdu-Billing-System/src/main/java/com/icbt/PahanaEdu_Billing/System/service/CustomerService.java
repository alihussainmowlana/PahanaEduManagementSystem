package com.icbt.PahanaEdu_Billing.System.service;

import com.icbt.PahanaEdu_Billing.System.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.icbt.PahanaEdu_Billing.System.repo.CustomerRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repository;

    public List<Customer> getAll() {
        return repository.findAll();
    }

    public Optional<Customer> getById(Long id) {
        return repository.findById(id);
    }

    public Optional<Customer> getByAccountNumber(String accountNumber) {
        return repository.findByAccountNumber(accountNumber);
    }

    public boolean accountNumberExists(String accountNumber) {
        return repository.findByAccountNumber(accountNumber).isPresent();
    }

    public Customer save(Customer customer) {
        // Generate unique account number if not provided
        if (customer.getAccountNumber() == null || customer.getAccountNumber().isEmpty()) {
            customer.setAccountNumber("ACC" + System.currentTimeMillis());
        }
        return repository.save(customer);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}