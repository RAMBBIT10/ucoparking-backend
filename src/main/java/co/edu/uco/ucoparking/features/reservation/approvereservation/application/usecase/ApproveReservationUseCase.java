package co.edu.uco.ucoparking.features.reservation.approvereservation.application.usecase;
import co.edu.uco.ucoparking.domain.model.Reservation; import java.util.UUID;
public interface ApproveReservationUseCase { Reservation execute(UUID reservationId); }
