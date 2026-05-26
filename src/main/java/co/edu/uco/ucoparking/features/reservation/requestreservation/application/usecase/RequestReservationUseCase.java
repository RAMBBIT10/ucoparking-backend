package co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase;
import co.edu.uco.ucoparking.domain.model.Reservation;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.domain.RequestReservationDomain;
public interface RequestReservationUseCase {
    Reservation execute(RequestReservationDomain domain);
}
