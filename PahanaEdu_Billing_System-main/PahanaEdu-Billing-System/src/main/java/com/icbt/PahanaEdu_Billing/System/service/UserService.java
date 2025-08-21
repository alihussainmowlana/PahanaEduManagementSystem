package com.icbt.PahanaEdu_Billing.System.service;

import com.icbt.PahanaEdu_Billing.System.model.User;
import org.springframework.stereotype.Service;
import com.icbt.PahanaEdu_Billing.System.repo.UserRepository;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;

        // Seed default user if doesn't exist
        if (repo.findByUsername("admin").isEmpty()) {
            repo.save(new User("admin", "admin123"));
        }
    }

    public Optional<User> authenticate(String username, String password) {
        return repo.findByUsername(username)
                .filter(u -> u.getPassword().equals(password));
    }
}
