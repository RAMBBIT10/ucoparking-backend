package co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto.RequestReservationDto;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto.ReservationResponseDto;
public interface RequestReservationInput {
    ReservationResponseDto execute(RequestReservationDto data);
}
