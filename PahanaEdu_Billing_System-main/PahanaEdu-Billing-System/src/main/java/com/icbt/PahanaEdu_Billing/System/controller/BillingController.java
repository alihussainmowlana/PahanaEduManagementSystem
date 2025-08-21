package com.icbt.PahanaEdu_Billing.System.controller;

import com.icbt.PahanaEdu_Billing.System.model.Bill;
import com.icbt.PahanaEdu_Billing.System.model.BillItem;
import com.icbt.PahanaEdu_Billing.System.model.Customer;
import com.icbt.PahanaEdu_Billing.System.model.Item;
import com.icbt.PahanaEdu_Billing.System.service.BillService;
import com.icbt.PahanaEdu_Billing.System.service.CustomerService;
import com.icbt.PahanaEdu_Billing.System.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/billing")
public class BillingController {

    @Autowired
    private BillService billService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private ItemService itemService;

    // Display all bills
    @GetMapping
    public String listBills(Model model, @RequestParam(required = false) String keyword) {
        if(keyword != null && !keyword.isEmpty()) {
            model.addAttribute("bills", billService.searchBills(keyword));
        } else {
            model.addAttribute("bills", billService.getAllBills());
        }
        return "bills"; // bills.html
    }
    // Show Add Bill page
    @GetMapping("/new")
    public String newBill(Model model) {
        model.addAttribute("customers", customerService.getAll());
        model.addAttribute("items", itemService.getAll());
        return "add-bill-items"; // add-bill.html
    }

    // Save bill
    @PostMapping("/save")
    public String saveBill(
            @RequestParam Long customerId,
            @RequestParam(required = false) List<Long> itemIds,
            @RequestParam(required = false) List<Integer> quantities
    ) {
        Customer customer = customerService.getById(customerId).orElse(null);
        if(customer == null) return "redirect:/billing";

        Bill bill = new Bill();
        bill.setCustomer(customer);
        bill.setDate(LocalDateTime.now());

        List<BillItem> billItems = new ArrayList<>();
        double total = 0;

        if(itemIds != null) {
            for(int i=0;i<itemIds.size();i++){
                Long itemId = itemIds.get(i);
                int qty = quantities.get(i);
                if(qty <= 0) continue;
                Item item = itemService.getById(itemId).orElse(null);
                if(item == null) continue;

                BillItem bi = new BillItem();
                bi.setBill(bill);
                bi.setItem(item);
                bi.setQuantity(qty);
                bi.setSubtotal(qty * item.getPrice());
                total += bi.getSubtotal();
                billItems.add(bi);
            }
        }

        bill.setTotal(total);
        bill.setBillItems(billItems);
        billService.saveBill(bill);

        return "redirect:/billing";
    }

    // View / Print bill
    @GetMapping("/view/{id}")
    public String viewBill(@PathVariable Long id, Model model) {
        Bill bill = billService.getBillById(id);
        if(bill == null) return "redirect:/billing";
        model.addAttribute("bill", bill);
        return "viewbill"; // view-bill.html
    }

    // Delete bill
    @GetMapping("/delete/{id}")
    public String deleteBill(@PathVariable Long id) {
        billService.deleteBill(id);
        return "redirect:/billing";
    }

    // Edit bill
    @GetMapping("/edit/{id}")
    public String editBill(@PathVariable Long id, Model model) {
        Bill bill = billService.getBillById(id);
        if(bill == null) return "redirect:/billing";
        model.addAttribute("bill", bill);
        model.addAttribute("customers", customerService.getAll());
        model.addAttribute("items", itemService.getAll());
        return "add-bill-items"; // similar to add-bill.html with prefilled values
    }
}
