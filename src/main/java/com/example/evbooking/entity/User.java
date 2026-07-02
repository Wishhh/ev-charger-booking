package com.example.evbooking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users") // Laravel: protected $table = 'users';
@Getter
@Setter
public class User {

    @Id // Laravel: primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Laravel: auto-increment
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // "ROLE_ADMIN" or "ROLE_CUSTOMER"
}
