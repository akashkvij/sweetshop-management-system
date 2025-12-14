package com.kata.sweetshop.controller;

import com.kata.sweetshop.entity.Sweet;
import com.kata.sweetshop.service.SweetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sweets")
public class SweetController {

    @Autowired private SweetService service;

    @GetMapping
    public List<Sweet> getAll() { return service.getAllSweets(); }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')") 
    public Sweet add(@RequestBody Sweet sweet) { return service.saveSweet(sweet); }

    @GetMapping("/search")
    public List<Sweet> search(@RequestParam String keyword) { return service.search(keyword); }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Sweet update(@PathVariable Long id, @RequestBody Sweet sweet) {
        Sweet existing = service.getSweetById(id);
        existing.setName(sweet.getName());
        existing.setPrice(sweet.getPrice());
        existing.setCategory(sweet.getCategory());
        existing.setQuantity(sweet.getQuantity());
        return service.saveSweet(existing);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String delete(@PathVariable Long id) {
        service.deleteSweet(id);
        return "Deleted";
    }

    @PostMapping("/{id}/purchase")
    public String purchase(@PathVariable Long id) {
        Sweet sweet = service.getSweetById(id);
        if (sweet.getQuantity() > 0) {
            sweet.setQuantity(sweet.getQuantity() - 1);
            service.saveSweet(sweet);
            return "Purchased";
        }
        return "Out of stock";
    }

    @PostMapping("/{id}/restock")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String restock(@PathVariable Long id, @RequestBody Map<String, Integer> payload) {
        Sweet sweet = service.getSweetById(id);
        sweet.setQuantity(sweet.getQuantity() + payload.get("amount"));
        service.saveSweet(sweet);
        return "Restocked";
    }
}

