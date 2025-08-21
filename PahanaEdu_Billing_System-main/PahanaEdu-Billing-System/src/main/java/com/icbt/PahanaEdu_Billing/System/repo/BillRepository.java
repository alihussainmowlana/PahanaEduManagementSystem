package com.icbt.PahanaEdu_Billing.System.repo;

import com.icbt.PahanaEdu_Billing.System.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {
    // Get bills between two dates
    List<Bill> findByDateBetween(LocalDateTime start, LocalDateTime end);
    List<Bill> findTop5ByOrderByDateDesc();
    List<Bill> findByCustomerAccountNumberContainingOrCustomerNameContaining(String accountNumber, String name);

    // Get top N recent bills
    @Query(value = "SELECT * FROM bill ORDER BY date DESC LIMIT :limit", nativeQuery = true)
    List<Bill> findTopNByOrderByDateDesc(@Param("limit") int limit);
}