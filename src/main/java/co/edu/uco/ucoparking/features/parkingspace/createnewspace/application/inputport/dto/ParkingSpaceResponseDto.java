package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto;
import java.util.UUID;
public class ParkingSpaceResponseDto {
    private UUID id;
    private String spaceNumber;
    private String status;
    private String location;
    private String vehicleType;
    public ParkingSpaceResponseDto(UUID id, String spaceNumber, String status, String location, String vehicleType) {
        this.id = id; this.spaceNumber = spaceNumber; this.status = status;
        this.location = location; this.vehicleType = vehicleType;
    }
    public UUID getId() { return id; }
    public String getSpaceNumber() { return spaceNumber; }
    public String getStatus() { return status; }
    public String getLocation() { return location; }
    public String getVehicleType() { return vehicleType; }
}
