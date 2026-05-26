package co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport.dto;
import java.time.LocalDateTime; import java.util.UUID;
public class ReleaseReservationResponseDto {
    private UUID id; private String status; private LocalDateTime releasedAt;
    public ReleaseReservationResponseDto(UUID id, String status, LocalDateTime releasedAt) { this.id=id; this.status=status; this.releasedAt=releasedAt; }
    public UUID getId() { return id; } public String getStatus() { return status; } public LocalDateTime getReleasedAt() { return releasedAt; }
}
