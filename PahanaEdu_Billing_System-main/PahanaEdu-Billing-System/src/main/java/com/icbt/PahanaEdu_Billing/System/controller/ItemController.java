package com.icbt.PahanaEdu_Billing.System.controller;

import com.icbt.PahanaEdu_Billing.System.model.Item;
import com.icbt.PahanaEdu_Billing.System.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    // List all items
    @GetMapping
    public String getAllItems(Model model) {
        model.addAttribute("items", itemService.getAll());
        return "items";
    }

    // Show add form
    @GetMapping("/add")
    public String showAddItemForm(Model model) {
        model.addAttribute("item", new Item());
        return "add-item";
    }

    // Save new item
    @PostMapping("/add")
    public String addItem(@ModelAttribute Item item) {
        itemService.save(item);
        return "redirect:/items";
    }

    // Show an edit form
    @GetMapping("/edit/{id}")
    public String showEditItemForm(@PathVariable Long id, Model model) {
        Optional<Item> item = itemService.getById(id);
        if (item.isPresent()) {
            model.addAttribute("item", item.get());
            return "add-item"; // reuse the same form for edit
        }
        return "redirect:/items";
    }

    // Update item
    @PostMapping("/edit/{id}")
    public String updateItem(@PathVariable Long id, @ModelAttribute Item item) {
        item.setId(id);
        itemService.save(item);
        return "redirect:/items";
    }

    // Delete item
    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.delete(id);
        return "redirect:/items";
    }
}
