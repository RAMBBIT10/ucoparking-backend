package co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.impl;
import co.edu.uco.ucoparking.domain.model.Reservation;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.RequestReservationInput;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto.RequestReservationDto;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto.ReservationResponseDto;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.RequestReservationUseCase;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.domain.RequestReservationDomain;
import org.springframework.stereotype.Service;
@Service
public class RequestReservationInteractor implements RequestReservationInput {
    private final RequestReservationUseCase useCase;
    public RequestReservationInteractor(RequestReservationUseCase useCase) { this.useCase = useCase; }
    @Override
    public ReservationResponseDto execute(RequestReservationDto data) {
        var domain = new RequestReservationDomain();
        domain.setStudentId(data.getStudentId());
        domain.setSpaceId(data.getSpaceId());
        return toResponse(useCase.execute(domain));
    }
    private ReservationResponseDto toResponse(Reservation r) {
        return new ReservationResponseDto(r.getId(), r.getStudentId(), r.getSpaceId(), r.getStatus(), r.getRequestedAt(), r.getApprovedAt(), r.getReleasedAt());
    }
}
