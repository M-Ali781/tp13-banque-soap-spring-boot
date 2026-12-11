package com.example.demo.config;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;
import java.util.List;

@Configuration
public class DemoDataConfiguration {
    @Bean
    CommandLineRunner seedAccounts(CompteRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Date today = new Date();
                repository.saveAll(List.of(
                        new Compte(null, 5_000.00, today, TypeCompte.COURANT),
                        new Compte(null, 12_500.50, today, TypeCompte.EPARGNE),
                        new Compte(null, 950.75, today, TypeCompte.COURANT)
                ));
            }
        };
    }
}
