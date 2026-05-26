package co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport;
import co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport.dto.ReleaseReservationResponseDto;
import java.util.UUID;
public interface ReleaseReservationInput { ReleaseReservationResponseDto execute(UUID reservationId); }
