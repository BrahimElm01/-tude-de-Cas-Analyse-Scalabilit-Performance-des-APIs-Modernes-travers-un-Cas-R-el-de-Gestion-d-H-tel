package com.hotel.controller.soap;

import com.hotel.dto.ReservationDTO;
import com.hotel.mapper.ReservationMapper;
import com.hotel.model.Reservation;
import com.hotel.service.ReservationService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@WebService(serviceName = "ReservationService", targetNamespace = "http://hotel.com/soap")
@Service
@RequiredArgsConstructor
public class ReservationSoapService {
    
    private final ReservationService reservationService;
    private final ReservationMapper reservationMapper;
    
    @WebMethod
    public ReservationDTO createReservation(
            @WebParam(name = "clientId") Long clientId,
            @WebParam(name = "chambreId") Long chambreId,
            @WebParam(name = "dateDebut") String dateDebut,
            @WebParam(name = "dateFin") String dateFin,
            @WebParam(name = "preferences") String preferences) {
        Reservation reservation = reservationService.createReservation(
            clientId,
            chambreId,
            LocalDate.parse(dateDebut),
            LocalDate.parse(dateFin),
            preferences
        );
        return reservationMapper.toDTO(reservation);
    }
    
    @WebMethod
    public ReservationDTO getReservation(@WebParam(name = "id") Long id) {
        return reservationService.getReservation(id)
            .map(reservationMapper::toDTO)
            .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }
    
    @WebMethod
    public List<ReservationDTO> getAllReservations() {
        return reservationService.getAllReservations().stream()
            .map(reservationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @WebMethod
    public ReservationDTO updateReservation(
            @WebParam(name = "id") Long id,
            @WebParam(name = "clientId") Long clientId,
            @WebParam(name = "chambreId") Long chambreId,
            @WebParam(name = "dateDebut") String dateDebut,
            @WebParam(name = "dateFin") String dateFin,
            @WebParam(name = "preferences") String preferences) {
        Reservation reservation = reservationService.updateReservation(
            id,
            clientId,
            chambreId,
            dateDebut != null ? LocalDate.parse(dateDebut) : null,
            dateFin != null ? LocalDate.parse(dateFin) : null,
            preferences
        );
        return reservationMapper.toDTO(reservation);
    }
    
    @WebMethod
    public void deleteReservation(@WebParam(name = "id") Long id) {
        reservationService.deleteReservation(id);
    }
}

