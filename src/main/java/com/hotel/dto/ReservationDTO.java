package com.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long id;
    private Long clientId;
    private String clientNom;
    private String clientPrenom;
    private String clientEmail;
    private Long chambreId;
    private String chambreType;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String preferences;
}

