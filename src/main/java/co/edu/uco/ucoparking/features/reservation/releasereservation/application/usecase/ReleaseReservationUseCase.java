package co.edu.uco.ucoparking.features.reservation.releasereservation.application.usecase;
import co.edu.uco.ucoparking.domain.model.Reservation; import java.util.UUID;
public interface ReleaseReservationUseCase { Reservation execute(UUID reservationId); }
