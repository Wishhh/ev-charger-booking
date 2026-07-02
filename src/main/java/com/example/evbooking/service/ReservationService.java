package com.example.evbooking.service;

import com.example.evbooking.entity.Reservation;
import com.example.evbooking.entity.User;
import com.example.evbooking.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public List<Reservation> findByUser(User user) {
        return reservationRepository.findByUser(user);
    }

    public Reservation findById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    public Reservation save(Reservation reservation) {
        // Simple price calculation logic
        if (reservation.getStartTime() != null && reservation.getEndTime() != null && reservation.getCharger() != null) {
            long minutes = Duration.between(reservation.getStartTime(), reservation.getEndTime()).toMinutes();
            double hours = minutes / 60.0;
            reservation.setTotalPrice(hours * reservation.getCharger().getPricePerHour());
        }
        return reservationRepository.save(reservation);
    }

    public void deleteById(Long id) {
        reservationRepository.deleteById(id);
    }
}
