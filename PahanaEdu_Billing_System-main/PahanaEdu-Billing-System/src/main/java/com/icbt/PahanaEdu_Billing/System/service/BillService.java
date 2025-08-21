package com.icbt.PahanaEdu_Billing.System.service;


import com.icbt.PahanaEdu_Billing.System.model.Bill;
import com.icbt.PahanaEdu_Billing.System.repo.BillRepository;
import com.icbt.PahanaEdu_Billing.System.repo.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private ItemRepository itemRepository;

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id).orElse(null);
    }

    public Bill saveBill(Bill bill) {
        return billRepository.save(bill);
    }

    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }

    public List<Bill> searchBills(String keyword) {
        return billRepository.findByCustomerAccountNumberContainingOrCustomerNameContaining(keyword, keyword);
    }

    public List<Bill> getBillsThisMonth() {
        YearMonth currentMonth = YearMonth.now();
        LocalDate startDate = currentMonth.atDay(1);
        LocalDate endDate = currentMonth.atEndOfMonth();

        LocalDateTime startDateTime = startDate.atStartOfDay(); // 00:00 of the first day
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59); // 23:59:59 of the last day

        return billRepository.findByDateBetween(startDateTime, endDateTime);
    }

    public List<Bill> getRecentBills() {
        List<Bill> bills = billRepository.findTop5ByOrderByDateDesc();
        return bills != null ? bills : new ArrayList<>();
    }

}