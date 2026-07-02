package com.example.evbooking.controller;

import com.example.evbooking.entity.Charger;
import com.example.evbooking.entity.Reservation;
import com.example.evbooking.entity.ReservationStatus;
import com.example.evbooking.entity.Station;
import com.example.evbooking.service.ChargerService;
import com.example.evbooking.service.ReservationService;
import com.example.evbooking.service.StationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final StationService stationService;
    private final ChargerService chargerService;
    private final ReservationService reservationService;

    public AdminController(StationService stationService, ChargerService chargerService, ReservationService reservationService) {
        this.stationService = stationService;
        this.chargerService = chargerService;
        this.reservationService = reservationService;
    }

    // Stations
    @GetMapping("/stations")
    public String stations(Model model) {
        model.addAttribute("stations", stationService.findAll());
        return "admin/stations";
    }

    @PostMapping("/stations")
    public String saveStation(Station station) {
        stationService.save(station);
        return "redirect:/admin/stations";
    }

    @PostMapping("/stations/delete/{id}")
    public String deleteStation(@PathVariable Long id) {
        stationService.deleteById(id);
        return "redirect:/admin/stations";
    }

    // Chargers
    @GetMapping("/chargers")
    public String chargers(Model model) {
        model.addAttribute("chargers", chargerService.findAll());
        model.addAttribute("stations", stationService.findAll());
        return "admin/chargers";
    }

    @PostMapping("/chargers")
    public String saveCharger(Charger charger) {
        chargerService.save(charger);
        return "redirect:/admin/chargers";
    }

    @PostMapping("/chargers/delete/{id}")
    public String deleteCharger(@PathVariable Long id) {
        chargerService.deleteById(id);
        return "redirect:/admin/chargers";
    }

    // Reservations
    @GetMapping("/reservations")
    public String reservations(Model model) {
        model.addAttribute("reservations", reservationService.findAll());
        return "admin/reservations";
    }

    @PostMapping("/reservations/{id}/status")
    public String updateReservationStatus(@PathVariable Long id, @RequestParam ReservationStatus status) {
        Reservation reservation = reservationService.findById(id);
        if (reservation != null) {
            reservation.setStatus(status);
            reservationService.save(reservation);
        }
        return "redirect:/admin/reservations";
    }
}
