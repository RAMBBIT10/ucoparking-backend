package co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport.dto;
import java.util.UUID;
public class RejectReservationResponseDto {
    private UUID id; private String status;
    public RejectReservationResponseDto(UUID id, String status) { this.id=id; this.status=status; }
    public UUID getId() { return id; } public String getStatus() { return status; }
}
