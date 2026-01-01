package com.hotel.controller.graphql;

import com.hotel.dto.ReservationDTO;
import com.hotel.mapper.ReservationMapper;
import com.hotel.model.Reservation;
import com.hotel.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class ReservationGraphQLResolver {
    
    private final ReservationService reservationService;
    private final ReservationMapper reservationMapper;
    
    @QueryMapping
    public ReservationDTO reservation(@Argument Long id) {
        return reservationService.getReservation(id)
            .map(reservationMapper::toDTO)
            .orElse(null);
    }
    
    @QueryMapping
    public List<ReservationDTO> reservations() {
        return reservationService.getAllReservations().stream()
            .map(reservationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @MutationMapping
    public ReservationDTO createReservation(@Argument ReservationInput input) {
        Reservation reservation = reservationService.createReservation(
            input.getClientId(),
            input.getChambreId(),
            LocalDate.parse(input.getDateDebut()),
            LocalDate.parse(input.getDateFin()),
            input.getPreferences()
        );
        return reservationMapper.toDTO(reservation);
    }
    
    @MutationMapping
    public ReservationDTO updateReservation(
            @Argument Long id,
            @Argument ReservationInput input) {
        Reservation reservation = reservationService.updateReservation(
            id,
            input.getClientId(),
            input.getChambreId(),
            LocalDate.parse(input.getDateDebut()),
            LocalDate.parse(input.getDateFin()),
            input.getPreferences()
        );
        return reservationMapper.toDTO(reservation);
    }
    
    @MutationMapping
    public Boolean deleteReservation(@Argument Long id) {
        reservationService.deleteReservation(id);
        return true;
    }
}

