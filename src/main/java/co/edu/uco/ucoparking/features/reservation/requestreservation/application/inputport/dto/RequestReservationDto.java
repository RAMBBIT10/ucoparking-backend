package co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto;
import java.util.UUID;
public class RequestReservationDto {
    private UUID studentId;
    private UUID spaceId;
    public RequestReservationDto() {}
    public UUID getStudentId() { return studentId; }
    public void setStudentId(UUID studentId) { this.studentId = studentId; }
    public UUID getSpaceId() { return spaceId; }
    public void setSpaceId(UUID spaceId) { this.spaceId = spaceId; }
}
