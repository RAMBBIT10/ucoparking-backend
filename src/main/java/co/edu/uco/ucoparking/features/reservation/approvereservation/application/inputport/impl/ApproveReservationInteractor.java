package co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport.impl;
import co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport.ApproveReservationInput;
import co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport.dto.ApproveReservationResponseDto;
import co.edu.uco.ucoparking.features.reservation.approvereservation.application.usecase.ApproveReservationUseCase;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Service
public class ApproveReservationInteractor implements ApproveReservationInput {
    private final ApproveReservationUseCase useCase;
    public ApproveReservationInteractor(ApproveReservationUseCase useCase) { this.useCase = useCase; }
    @Override
    public ApproveReservationResponseDto execute(UUID reservationId) {
        var r = useCase.execute(reservationId);
        return new ApproveReservationResponseDto(r.getId(), r.getStatus(), r.getApprovedAt());
    }
}
