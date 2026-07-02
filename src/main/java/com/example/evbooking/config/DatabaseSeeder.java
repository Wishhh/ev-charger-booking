package com.example.evbooking.config;

import com.example.evbooking.entity.Charger;
import com.example.evbooking.entity.Station;
import com.example.evbooking.entity.User;
import com.example.evbooking.repository.ChargerRepository;
import com.example.evbooking.repository.StationRepository;
import com.example.evbooking.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Laravel Equivalent: DatabaseSeeder (php artisan db:seed)
@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final StationRepository stationRepository;
    private final ChargerRepository chargerRepository;
    private final PasswordEncoder passwordEncoder;

    public DatabaseSeeder(UserRepository userRepository, StationRepository stationRepository, ChargerRepository chargerRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.stationRepository = stationRepository;
        this.chargerRepository = chargerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("password"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);

            User customer = new User();
            customer.setUsername("customer");
            customer.setPassword(passwordEncoder.encode("password"));
            customer.setRole("ROLE_CUSTOMER");
            userRepository.save(customer);
            
            System.out.println("Database seeded with admin and customer.");
        }

        if (stationRepository.count() == 0) {
            Station station1 = new Station();
            station1.setName("Downtown EV Hub");
            station1.setLocation("123 Main St, Downtown");
            stationRepository.save(station1);

            Station station2 = new Station();
            station2.setName("Airport Superchargers");
            station2.setLocation("Terminal 2, Airport Blvd");
            stationRepository.save(station2);

            Charger charger1 = new Charger();
            charger1.setName("Charger A (Fast)");
            charger1.setPricePerHour(15.00);
            charger1.setStation(station1);
            chargerRepository.save(charger1);

            Charger charger2 = new Charger();
            charger2.setName("Charger B (Standard)");
            charger2.setPricePerHour(8.50);
            charger2.setStation(station1);
            chargerRepository.save(charger2);

            Charger charger3 = new Charger();
            charger3.setName("Supercharger 1");
            charger3.setPricePerHour(25.00);
            charger3.setStation(station2);
            chargerRepository.save(charger3);

            System.out.println("Database seeded with stations and chargers.");
        }
    }
}
