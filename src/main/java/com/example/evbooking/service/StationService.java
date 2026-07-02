package com.example.evbooking.service;

import com.example.evbooking.entity.Station;
import com.example.evbooking.repository.StationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StationService {
    private final StationRepository stationRepository;

    public StationService(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    public List<Station> findAll() {
        return stationRepository.findAll();
    }

    public Station save(Station station) {
        return stationRepository.save(station);
    }

    public Station findById(Long id) {
        return stationRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        stationRepository.deleteById(id);
    }
}
