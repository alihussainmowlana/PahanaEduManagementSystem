package com.icbt.PahanaEdu_Billing.System.repo;

import com.icbt.PahanaEdu_Billing.System.model.BillItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillItemRepository extends JpaRepository<BillItem, Long> { }
