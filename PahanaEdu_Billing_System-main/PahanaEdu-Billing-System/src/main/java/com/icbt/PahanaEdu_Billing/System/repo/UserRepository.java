package com.icbt.PahanaEdu_Billing.System.repo;

import java.util.Optional;

import com.icbt.PahanaEdu_Billing.System.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
