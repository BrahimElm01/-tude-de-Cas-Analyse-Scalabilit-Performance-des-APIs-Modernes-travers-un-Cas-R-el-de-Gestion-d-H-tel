package com.hotel.config;

import com.hotel.model.Client;
import com.hotel.model.Chambre;
import com.hotel.repository.ClientRepository;
import com.hotel.repository.ChambreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;
    
    @Override
    public void run(String... args) {
        // Créer des clients de test
        if (clientRepository.count() == 0) {
            for (int i = 1; i <= 10; i++) {
                Client client = new Client();
                client.setNom("Client" + i);
                client.setPrenom("Prenom" + i);
                client.setEmail("client" + i + "@example.com");
                client.setTelephone("012345678" + i);
                clientRepository.save(client);
            }
        }
        
        // Créer des chambres de test
        if (chambreRepository.count() == 0) {
            String[] types = {"Simple", "Double", "Suite", "Deluxe"};
            BigDecimal[] prix = {
                new BigDecimal("50.00"),
                new BigDecimal("80.00"),
                new BigDecimal("150.00"),
                new BigDecimal("200.00")
            };
            
            for (int i = 0; i < 20; i++) {
                Chambre chambre = new Chambre();
                chambre.setType(types[i % types.length]);
                chambre.setPrix(prix[i % prix.length]);
                chambre.setDisponible(true);
                chambreRepository.save(chambre);
            }
        }
    }
}

