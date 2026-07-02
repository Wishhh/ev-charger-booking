package com.example.evbooking.repository;

import com.example.evbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Laravel Equivalent: Eloquent Model queries (e.g., User::where('username', $username)->first())
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
