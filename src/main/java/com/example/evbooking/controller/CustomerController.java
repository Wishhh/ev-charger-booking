package com.example.evbooking.controller;

import com.example.evbooking.entity.Charger;
import com.example.evbooking.entity.Reservation;
import com.example.evbooking.entity.Station;
import com.example.evbooking.entity.User;
import com.example.evbooking.repository.UserRepository;
import com.example.evbooking.service.ChargerService;
import com.example.evbooking.service.ReservationService;
import com.example.evbooking.service.StationService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final StationService stationService;
    private final ChargerService chargerService;
    private final ReservationService reservationService;
    private final UserRepository userRepository;

    public CustomerController(StationService stationService, ChargerService chargerService, ReservationService reservationService, UserRepository userRepository) {
        this.stationService = stationService;
        this.chargerService = chargerService;
        this.reservationService = reservationService;
        this.userRepository = userRepository;
    }

    @GetMapping("/stations")
    public String viewStations(Model model) {
        model.addAttribute("stations", stationService.findAll());
        return "customer/stations";
    }

    @GetMapping("/stations/{id}/chargers")
    public String viewChargersByStation(@PathVariable Long id, Model model) {
        Station station = stationService.findById(id);
        if (station == null) return "redirect:/customer/stations";
        
        model.addAttribute("station", station);
        model.addAttribute("chargers", station.getChargers());
        return "customer/chargers";
    }

    @GetMapping("/chargers/{id}/book")
    public String bookChargerForm(@PathVariable Long id, Model model) {
        Charger charger = chargerService.findById(id);
        if (charger == null) return "redirect:/customer/stations";
        
        Reservation reservation = new Reservation();
        reservation.setCharger(charger);
        model.addAttribute("reservation", reservation);
        model.addAttribute("charger", charger);
        return "customer/reservation_form";
    }

    @PostMapping("/reservations")
    public String createReservation(@ModelAttribute Reservation reservation, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName()).orElse(null);
        if (user != null && reservation.getCharger() != null && reservation.getCharger().getId() != null) {
            Charger fullCharger = chargerService.findById(reservation.getCharger().getId());
            reservation.setCharger(fullCharger);
            reservation.setUser(user);
            reservationService.save(reservation);
        }
        return "redirect:/customer/reservations";
    }

    @GetMapping("/reservations")
    public String viewReservations(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName()).orElse(null);
        if (user != null) {
            model.addAttribute("reservations", reservationService.findByUser(user));
        }
        return "customer/reservations";
    }
}
