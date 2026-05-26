package co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport;
import co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport.dto.RejectReservationResponseDto;
import java.util.UUID;
public interface RejectReservationInput { RejectReservationResponseDto execute(UUID reservationId); }
