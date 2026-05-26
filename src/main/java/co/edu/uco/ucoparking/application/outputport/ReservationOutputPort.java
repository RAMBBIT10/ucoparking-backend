package co.edu.uco.ucoparking.application.outputport;

import co.edu.uco.ucoparking.domain.model.Reservation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationOutputPort {
    Reservation create(Reservation reservation);
    Optional<Reservation> findById(UUID id);
    List<Reservation> findAll();
    List<Reservation> findByStatus(String status);
    Reservation update(Reservation reservation);
    boolean existsActiveByStudentId(UUID studentId);
    boolean existsActiveBySpaceId(UUID spaceId);
}
