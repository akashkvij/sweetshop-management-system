package com.kata.sweetshop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kata.sweetshop.entity.Sweet;

public interface SweetRepository extends JpaRepository<Sweet, Long>{
	List<Sweet> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(String name, String category);
    List<Sweet> findByPriceBetween(Double min, Double max);

}
