package com.kata.sweetshop.service;


import com.kata.sweetshop.entity.Sweet;
import com.kata.sweetshop.repository.SweetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SweetService {
    
    @Autowired private SweetRepository repository;

    public List<Sweet> getAllSweets() { return repository.findAll(); }
    
    public Sweet saveSweet(Sweet sweet) { return repository.save(sweet); }
    
    public Sweet getSweetById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Sweet not found"));
    }
    
    public void deleteSweet(Long id) { repository.deleteById(id); }

    public List<Sweet> search(String keyword) {
        return repository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword);
    }
}