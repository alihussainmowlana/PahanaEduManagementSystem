package com.icbt.PahanaEdu_Billing.System.repo;

import com.icbt.PahanaEdu_Billing.System.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}