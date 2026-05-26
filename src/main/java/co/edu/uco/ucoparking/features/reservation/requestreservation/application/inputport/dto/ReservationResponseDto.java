package co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto;
import java.time.LocalDateTime;
import java.util.UUID;
public class ReservationResponseDto {
    private UUID id;
    private UUID studentId;
    private UUID spaceId;
    private String status;
    private LocalDateTime requestedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime releasedAt;
    public ReservationResponseDto(UUID id, UUID studentId, UUID spaceId, String status,
                                   LocalDateTime requestedAt, LocalDateTime approvedAt, LocalDateTime releasedAt) {
        this.id = id; this.studentId = studentId; this.spaceId = spaceId; this.status = status;
        this.requestedAt = requestedAt; this.approvedAt = approvedAt; this.releasedAt = releasedAt;
    }
    public UUID getId() { return id; }
    public UUID getStudentId() { return studentId; }
    public UUID getSpaceId() { return spaceId; }
    public String getStatus() { return status; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public LocalDateTime getApprovedAt() { return approvedAt; }
    public LocalDateTime getReleasedAt() { return releasedAt; }
}
