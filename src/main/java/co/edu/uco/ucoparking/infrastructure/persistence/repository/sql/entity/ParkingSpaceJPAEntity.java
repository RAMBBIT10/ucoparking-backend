package co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "parking_spaces")
public class ParkingSpaceJPAEntity {

    @Id
    @Column(name = "id", columnDefinition = "uuid")
    private UUID id;

    @Column(name = "space_number", nullable = false, unique = true, length = 10)
    private String spaceNumber;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    @Column(name = "location", nullable = false, length = 80)
    private String location;

    @Column(name = "vehicle_type", nullable = false, length = 30)
    private String vehicleType;

    public ParkingSpaceJPAEntity() {}

    public ParkingSpaceJPAEntity(UUID id, String spaceNumber, String status, String location, String vehicleType) {
        this.id = id; this.spaceNumber = spaceNumber; this.status = status;
        this.location = location; this.vehicleType = vehicleType;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getSpaceNumber() { return spaceNumber; }
    public void setSpaceNumber(String spaceNumber) { this.spaceNumber = spaceNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
}
