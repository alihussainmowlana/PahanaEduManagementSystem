package com.icbt.PahanaEdu_Billing.System.controller;

import com.icbt.PahanaEdu_Billing.System.model.Bill;
import com.icbt.PahanaEdu_Billing.System.service.BillService;
import com.icbt.PahanaEdu_Billing.System.service.CustomerService;
import com.icbt.PahanaEdu_Billing.System.service.ItemService;
import jakarta.servlet.http.HttpSession;
import com.icbt.PahanaEdu_Billing.System.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.icbt.PahanaEdu_Billing.System.service.UserService;

import java.util.List;

@Controller
public class AuthController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private ItemService itemService;

    @Autowired
    private BillService billingService;

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // looks for templates/login.html
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        return service.authenticate(username, password)
                .map(user -> {
                    session.setAttribute("user", user);
                    return "redirect:/dashboard";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid credentials");
                    return "login";
                });
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("totalCustomers", customerService.getAll().size());
        model.addAttribute("totalItems", itemService.getAll().size());
        model.addAttribute("totalBillsThisMonth", billingService.getBillsThisMonth().size());
        model.addAttribute("recentBills", billingService.getRecentBills());
        return "dashboard";
    }

    @GetMapping("/help")
    public String help(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("username", user.getUsername());
        return "help";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }
}

