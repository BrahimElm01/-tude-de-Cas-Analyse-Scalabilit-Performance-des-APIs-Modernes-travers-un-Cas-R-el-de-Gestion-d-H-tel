package com.hotel.controller.grpc;

import com.hotel.dto.ReservationDTO;
import com.hotel.grpc.ReservationServiceGrpc;
import com.hotel.grpc.ReservationProto.*;
import com.hotel.mapper.ReservationMapper;
import com.hotel.model.Reservation;
import com.hotel.service.ReservationService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

import java.time.LocalDate;
import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class ReservationGrpcServiceImpl extends ReservationServiceGrpc.ReservationServiceImplBase {
    
    private final ReservationService reservationService;
    private final ReservationMapper reservationMapper;
    
    @Override
    public void createReservation(CreateReservationRequest request, 
                                  StreamObserver<ReservationResponse> responseObserver) {
        try {
            Reservation reservation = reservationService.createReservation(
                request.getClientId(),
                request.getChambreId(),
                LocalDate.parse(request.getDateDebut()),
                LocalDate.parse(request.getDateFin()),
                request.getPreferences()
            );
            
            ReservationResponse response = toGrpcResponse(reservationMapper.toDTO(reservation));
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
    
    @Override
    public void getReservation(GetReservationRequest request,
                              StreamObserver<ReservationResponse> responseObserver) {
        try {
            ReservationDTO dto = reservationService.getReservation(request.getId())
                .map(reservationMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
            
            ReservationResponse response = toGrpcResponse(dto);
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
    
    @Override
    public void getAllReservations(GetAllReservationsRequest request,
                                  StreamObserver<ReservationListResponse> responseObserver) {
        try {
            List<ReservationDTO> reservations = reservationService.getAllReservations().stream()
                .map(reservationMapper::toDTO)
                .toList();
            
            ReservationListResponse.Builder builder = ReservationListResponse.newBuilder();
            reservations.forEach(dto -> builder.addReservations(toGrpcResponse(dto)));
            
            responseObserver.onNext(builder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
    
    @Override
    public void updateReservation(UpdateReservationRequest request,
                                 StreamObserver<ReservationResponse> responseObserver) {
        try {
            Reservation reservation = reservationService.updateReservation(
                request.getId(),
                request.getClientId(),
                request.getChambreId(),
                LocalDate.parse(request.getDateDebut()),
                LocalDate.parse(request.getDateFin()),
                request.getPreferences()
            );
            
            ReservationResponse response = toGrpcResponse(reservationMapper.toDTO(reservation));
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
    
    @Override
    public void deleteReservation(DeleteReservationRequest request,
                                 StreamObserver<DeleteReservationResponse> responseObserver) {
        try {
            reservationService.deleteReservation(request.getId());
            DeleteReservationResponse response = DeleteReservationResponse.newBuilder()
                .setSuccess(true)
                .build();
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
    
    private ReservationResponse toGrpcResponse(ReservationDTO dto) {
        return ReservationResponse.newBuilder()
            .setId(dto.getId())
            .setClientId(dto.getClientId())
            .setClientNom(dto.getClientNom())
            .setClientPrenom(dto.getClientPrenom())
            .setClientEmail(dto.getClientEmail())
            .setChambreId(dto.getChambreId())
            .setChambreType(dto.getChambreType())
            .setDateDebut(dto.getDateDebut().toString())
            .setDateFin(dto.getDateFin().toString())
            .setPreferences(dto.getPreferences() != null ? dto.getPreferences() : "")
            .build();
    }
}

