package com.masood.shopnow.repository;

import com.masood.shopnow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}