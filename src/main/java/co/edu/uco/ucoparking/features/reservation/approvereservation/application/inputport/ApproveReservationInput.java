package co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport;
import co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport.dto.ApproveReservationResponseDto;
import java.util.UUID;
public interface ApproveReservationInput { ApproveReservationResponseDto execute(UUID reservationId); }
