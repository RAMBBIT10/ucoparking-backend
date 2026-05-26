package co.edu.uco.ucoparking.domain.model;

import java.util.UUID;

public class ParkingSpace {

    private UUID id;
    private String spaceNumber;
    private String status;
    private String location;
    private String vehicleType;

    public ParkingSpace(UUID id, String spaceNumber, String status, String location, String vehicleType) {
        setId(id);
        setSpaceNumber(spaceNumber);
        setStatus(status);
        setLocation(location);
        setVehicleType(vehicleType);
    }

    public UUID getId() { return id; }
    public String getSpaceNumber() { return spaceNumber; }
    public String getStatus() { return status; }
    public String getLocation() { return location; }
    public String getVehicleType() { return vehicleType; }

    private void setId(UUID id) {
        if (id == null) throw new IllegalArgumentException("El id del espacio es obligatorio.");
        this.id = id;
    }

    private void setSpaceNumber(String spaceNumber) {
        if (spaceNumber == null || spaceNumber.trim().isEmpty())
            throw new IllegalArgumentException("El número de espacio es obligatorio.");
        this.spaceNumber = spaceNumber.trim().toUpperCase();
    }

    private void setStatus(String status) {
        if (status == null || status.trim().isEmpty())
            throw new IllegalArgumentException("El estado del espacio es obligatorio.");
        this.status = status.trim().toUpperCase();
    }

    private void setLocation(String location) {
        if (location == null || location.trim().isEmpty())
            throw new IllegalArgumentException("La ubicación del espacio es obligatoria.");
        this.location = location.trim();
    }

    private void setVehicleType(String vehicleType) {
        if (vehicleType == null || vehicleType.trim().isEmpty())
            throw new IllegalArgumentException("El tipo de vehículo del espacio es obligatorio.");
        this.vehicleType = vehicleType.trim();
    }
}
