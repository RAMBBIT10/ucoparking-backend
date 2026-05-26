package co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport.impl;
import co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport.RejectReservationInput;
import co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport.dto.RejectReservationResponseDto;
import co.edu.uco.ucoparking.features.reservation.rejectreservation.application.usecase.RejectReservationUseCase;
import org.springframework.stereotype.Service; import java.util.UUID;
@Service
public class RejectReservationInteractor implements RejectReservationInput {
    private final RejectReservationUseCase useCase;
    public RejectReservationInteractor(RejectReservationUseCase useCase) { this.useCase = useCase; }
    @Override public RejectReservationResponseDto execute(UUID reservationId) {
        var r = useCase.execute(reservationId);
        return new RejectReservationResponseDto(r.getId(), r.getStatus());
    }
}
