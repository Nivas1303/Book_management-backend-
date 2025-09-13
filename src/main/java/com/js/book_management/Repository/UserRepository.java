package com.js.book_management.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.js.book_management.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
 Optional<User> findByUsername(String username);
}
