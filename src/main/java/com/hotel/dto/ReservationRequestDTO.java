package com.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequestDTO {
    @NotNull
    private Long clientId;
    
    @NotNull
    private Long chambreId;
    
    @NotNull
    private LocalDate dateDebut;
    
    @NotNull
    private LocalDate dateFin;
    
    private String preferences;
}

