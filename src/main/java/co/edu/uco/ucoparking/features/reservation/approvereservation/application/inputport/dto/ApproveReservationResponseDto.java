package co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport.dto;
import java.time.LocalDateTime; import java.util.UUID;
public class ApproveReservationResponseDto {
    private UUID id; private String status; private LocalDateTime approvedAt;
    public ApproveReservationResponseDto(UUID id, String status, LocalDateTime approvedAt) { this.id=id; this.status=status; this.approvedAt=approvedAt; }
    public UUID getId() { return id; } public String getStatus() { return status; } public LocalDateTime getApprovedAt() { return approvedAt; }
}
