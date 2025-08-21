package com.icbt.PahanaEdu_Billing.System.config;

import com.icbt.PahanaEdu_Billing.System.model.Customer;
import com.icbt.PahanaEdu_Billing.System.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only insert if no customers exist
        if (customerRepository.count() == 0) {
            List<Customer> customers = Arrays.asList(
                    new Customer("CUST001", "John Silva", "123 Galle Road, Colombo", "0112345678"),
                    new Customer("CUST002", "Maria Perera", "45 Union Place, Colombo", "0113456789"),
                    new Customer("CUST003", "Kamal Fernando", "67 Main Street, Negombo", "0312233445"),
                    new Customer("CUST004", "Saman Kumara", "89 Kandy Road, Kandy", "0812345678"),
                    new Customer("CUST005", "Nimal Jayasuriya", "12 Beach Road, Galle", "0912345678"),
                    new Customer("CUST006", "Anusha Rathnayake", "77 Temple Road, Matara", "0412345678")
                    );

            for (Customer c : customers) {
                // Extra safety: only save if account number not already present
                if (!customerRepository.existsByAccountNumber(c.getAccountNumber())) {
                    customerRepository.save(c);
                }
            }

            System.out.println("Sample customers created");
        }
    }
}
