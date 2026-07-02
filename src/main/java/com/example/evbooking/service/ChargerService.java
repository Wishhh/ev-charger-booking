package com.example.evbooking.service;

import com.example.evbooking.entity.Charger;
import com.example.evbooking.repository.ChargerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChargerService {
    private final ChargerRepository chargerRepository;

    public ChargerService(ChargerRepository chargerRepository) {
        this.chargerRepository = chargerRepository;
    }

    public List<Charger> findAll() {
        return chargerRepository.findAll();
    }

    public Charger save(Charger charger) {
        return chargerRepository.save(charger);
    }

    public Charger findById(Long id) {
        return chargerRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        chargerRepository.deleteById(id);
    }
}
