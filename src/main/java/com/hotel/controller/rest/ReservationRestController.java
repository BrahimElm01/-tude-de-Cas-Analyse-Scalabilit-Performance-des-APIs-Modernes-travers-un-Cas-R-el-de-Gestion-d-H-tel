package com.hotel.controller.rest;

import com.hotel.dto.ReservationDTO;
import com.hotel.dto.ReservationRequestDTO;
import com.hotel.mapper.ReservationMapper;
import com.hotel.model.Reservation;
import com.hotel.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rest/reservations")
@RequiredArgsConstructor
public class ReservationRestController {
    
    private final ReservationService reservationService;
    private final ReservationMapper reservationMapper;
    
    @PostMapping
    public ResponseEntity<ReservationDTO> createReservation(@Valid @RequestBody ReservationRequestDTO request) {
        Reservation reservation = reservationService.createReservation(
            request.getClientId(),
            request.getChambreId(),
            request.getDateDebut(),
            request.getDateFin(),
            request.getPreferences()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(reservationMapper.toDTO(reservation));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ReservationDTO> getReservation(@PathVariable Long id) {
        return reservationService.getReservation(id)
            .map(reservation -> ResponseEntity.ok(reservationMapper.toDTO(reservation)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping
    public ResponseEntity<List<ReservationDTO>> getAllReservations() {
        List<ReservationDTO> reservations = reservationService.getAllReservations().stream()
            .map(reservationMapper::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(reservations);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ReservationDTO> updateReservation(
            @PathVariable Long id,
            @Valid @RequestBody ReservationRequestDTO request) {
        Reservation reservation = reservationService.updateReservation(
            id,
            request.getClientId(),
            request.getChambreId(),
            request.getDateDebut(),
            request.getDateFin(),
            request.getPreferences()
        );
        return ResponseEntity.ok(reservationMapper.toDTO(reservation));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }
}

