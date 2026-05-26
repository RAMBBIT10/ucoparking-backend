package co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport.impl;
import co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport.ReleaseReservationInput;
import co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport.dto.ReleaseReservationResponseDto;
import co.edu.uco.ucoparking.features.reservation.releasereservation.application.usecase.ReleaseReservationUseCase;
import org.springframework.stereotype.Service; import java.util.UUID;
@Service
public class ReleaseReservationInteractor implements ReleaseReservationInput {
    private final ReleaseReservationUseCase useCase;
    public ReleaseReservationInteractor(ReleaseReservationUseCase useCase) { this.useCase = useCase; }
    @Override public ReleaseReservationResponseDto execute(UUID reservationId) {
        var r = useCase.execute(reservationId);
        return new ReleaseReservationResponseDto(r.getId(), r.getStatus(), r.getReleasedAt());
    }
}
