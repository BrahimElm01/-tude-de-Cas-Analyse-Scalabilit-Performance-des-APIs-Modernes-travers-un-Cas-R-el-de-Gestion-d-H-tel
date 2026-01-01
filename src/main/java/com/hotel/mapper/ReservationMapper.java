package com.hotel.mapper;

import com.hotel.dto.ReservationDTO;
import com.hotel.model.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {
    
    public ReservationDTO toDTO(Reservation reservation) {
        ReservationDTO dto = new ReservationDTO();
        dto.setId(reservation.getId());
        dto.setClientId(reservation.getClient().getId());
        dto.setClientNom(reservation.getClient().getNom());
        dto.setClientPrenom(reservation.getClient().getPrenom());
        dto.setClientEmail(reservation.getClient().getEmail());
        dto.setChambreId(reservation.getChambre().getId());
        dto.setChambreType(reservation.getChambre().getType());
        dto.setDateDebut(reservation.getDateDebut());
        dto.setDateFin(reservation.getDateFin());
        dto.setPreferences(reservation.getPreferences());
        return dto;
    }
}

