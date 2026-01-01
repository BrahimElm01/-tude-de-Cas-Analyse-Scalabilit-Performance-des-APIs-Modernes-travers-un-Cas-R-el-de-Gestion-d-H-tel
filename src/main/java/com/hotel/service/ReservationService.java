package com.hotel.service;

import com.hotel.model.Client;
import com.hotel.model.Chambre;
import com.hotel.model.Reservation;
import com.hotel.repository.ClientRepository;
import com.hotel.repository.ChambreRepository;
import com.hotel.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReservationService {
    
    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;
    
    @Transactional
    public Reservation createReservation(Long clientId, Long chambreId, 
                                        java.time.LocalDate dateDebut, 
                                        java.time.LocalDate dateFin, 
                                        String preferences) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new RuntimeException("Client not found"));
        
        Chambre chambre = chambreRepository.findById(chambreId)
            .orElseThrow(() -> new RuntimeException("Chambre not found"));
        
        if (!chambre.getDisponible()) {
            throw new RuntimeException("Chambre not available");
        }
        
        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setChambre(chambre);
        reservation.setDateDebut(dateDebut);
        reservation.setDateFin(dateFin);
        reservation.setPreferences(preferences);
        
        chambre.setDisponible(false);
        chambreRepository.save(chambre);
        
        return reservationRepository.save(reservation);
    }
    
    public Optional<Reservation> getReservation(Long id) {
        return reservationRepository.findById(id);
    }
    
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
    
    @Transactional
    public Reservation updateReservation(Long id, Long clientId, Long chambreId,
                                         java.time.LocalDate dateDebut,
                                         java.time.LocalDate dateFin,
                                         String preferences) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Reservation not found"));
        
        if (clientId != null) {
            Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
            reservation.setClient(client);
        }
        
        if (chambreId != null && !reservation.getChambre().getId().equals(chambreId)) {
            Chambre oldChambre = reservation.getChambre();
            oldChambre.setDisponible(true);
            chambreRepository.save(oldChambre);
            
            Chambre newChambre = chambreRepository.findById(chambreId)
                .orElseThrow(() -> new RuntimeException("Chambre not found"));
            if (!newChambre.getDisponible()) {
                throw new RuntimeException("Chambre not available");
            }
            newChambre.setDisponible(false);
            chambreRepository.save(newChambre);
            reservation.setChambre(newChambre);
        }
        
        if (dateDebut != null) {
            reservation.setDateDebut(dateDebut);
        }
        if (dateFin != null) {
            reservation.setDateFin(dateFin);
        }
        if (preferences != null) {
            reservation.setPreferences(preferences);
        }
        
        return reservationRepository.save(reservation);
    }
    
    @Transactional
    public void deleteReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Reservation not found"));
        
        Chambre chambre = reservation.getChambre();
        chambre.setDisponible(true);
        chambreRepository.save(chambre);
        
        reservationRepository.deleteById(id);
    }
}

