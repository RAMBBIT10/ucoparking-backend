package co.edu.uco.ucoparking.application.outputport;

import co.edu.uco.ucoparking.domain.model.ParkingSpace;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ParkingSpaceOutputPort {
    ParkingSpace create(ParkingSpace space);
    Optional<ParkingSpace> findById(UUID id);
    List<ParkingSpace> findAll();
    List<ParkingSpace> findByStatus(String status);
    ParkingSpace update(ParkingSpace space);
    boolean existsBySpaceNumber(String spaceNumber);
}
