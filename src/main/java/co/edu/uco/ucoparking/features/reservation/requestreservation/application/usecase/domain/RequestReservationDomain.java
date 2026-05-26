package co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.domain;
import java.util.UUID;
public class RequestReservationDomain {
    private UUID studentId;
    private UUID spaceId;
    public RequestReservationDomain() {}
    public UUID getStudentId() { return studentId; }
    public void setStudentId(UUID studentId) { this.studentId = studentId; }
    public UUID getSpaceId() { return spaceId; }
    public void setSpaceId(UUID spaceId) { this.spaceId = spaceId; }
}
