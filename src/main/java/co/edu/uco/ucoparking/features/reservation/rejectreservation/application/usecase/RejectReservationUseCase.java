package co.edu.uco.ucoparking.features.reservation.rejectreservation.application.usecase;
import co.edu.uco.ucoparking.domain.model.Reservation; import java.util.UUID;
public interface RejectReservationUseCase { Reservation execute(UUID reservationId); }
