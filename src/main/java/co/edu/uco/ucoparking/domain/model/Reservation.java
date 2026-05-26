package co.edu.uco.ucoparking.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {

    private UUID id;
    private UUID studentId;
    private UUID spaceId;
    private String status;
    private LocalDateTime requestedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime releasedAt;

    public Reservation(UUID id, UUID studentId, UUID spaceId, String status,
                       LocalDateTime requestedAt, LocalDateTime approvedAt, LocalDateTime releasedAt) {
        setId(id);
        setStudentId(studentId);
        setSpaceId(spaceId);
        setStatus(status);
        this.requestedAt = requestedAt;
        this.approvedAt = approvedAt;
        this.releasedAt = releasedAt;
    }

    public UUID getId() { return id; }
    public UUID getStudentId() { return studentId; }
    public UUID getSpaceId() { return spaceId; }
    public String getStatus() { return status; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public LocalDateTime getApprovedAt() { return approvedAt; }
    public LocalDateTime getReleasedAt() { return releasedAt; }

    private void setId(UUID id) {
        if (id == null) throw new IllegalArgumentException("El id de la reserva es obligatorio.");
        this.id = id;
    }

    private void setStudentId(UUID studentId) {
        if (studentId == null) throw new IllegalArgumentException("El estudiante es obligatorio.");
        this.studentId = studentId;
    }

    private void setSpaceId(UUID spaceId) {
        if (spaceId == null) throw new IllegalArgumentException("El espacio es obligatorio.");
        this.spaceId = spaceId;
    }

    private void setStatus(String status) {
        if (status == null || status.trim().isEmpty())
            throw new IllegalArgumentException("El estado de la reserva es obligatorio.");
        this.status = status.trim().toUpperCase();
    }
}
