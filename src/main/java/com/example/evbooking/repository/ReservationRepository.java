package com.example.evbooking.repository;

import com.example.evbooking.entity.Reservation;
import com.example.evbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUser(User user);
}
