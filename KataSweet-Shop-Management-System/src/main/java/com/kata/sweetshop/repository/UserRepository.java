package com.kata.sweetshop.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kata.sweetshop.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByUsername(String username);
}
