package co.edu.uco.ucoparking.features.reservation.releasereservation.application.usecase.impl;
import co.edu.uco.ucoparking.application.outputport.ParkingSpaceOutputPort;
import co.edu.uco.ucoparking.application.outputport.ReservationOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.domain.model.*;
import co.edu.uco.ucoparking.features.reservation.releasereservation.application.usecase.ReleaseReservationUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime; import java.util.UUID;
@Service
public class ReleaseReservationUseCaseImpl implements ReleaseReservationUseCase {
    private final ReservationOutputPort reservationOutputPort;
    private final ParkingSpaceOutputPort spaceOutputPort;
    public ReleaseReservationUseCaseImpl(ReservationOutputPort reservationOutputPort, ParkingSpaceOutputPort spaceOutputPort) {
        this.reservationOutputPort = reservationOutputPort; this.spaceOutputPort = spaceOutputPort;
    }
    @Override @Transactional
    public Reservation execute(UUID reservationId) {
        var reservation = reservationOutputPort.findById(reservationId)
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.RESERVATION_NOT_FOUND.getMessage()));
        if (!reservation.getStatus().equals(ReservationStatus.APPROVED.name()))
            throw new UcoParkingException(MessagesEnum.RESERVATION_NOT_APPROVED.getMessage());
        var space = spaceOutputPort.findById(reservation.getSpaceId())
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.SPACE_NOT_FOUND.getMessage()));
        spaceOutputPort.update(new ParkingSpace(space.getId(), space.getSpaceNumber(), SpaceStatus.AVAILABLE.name(), space.getLocation(), space.getVehicleType()));
        return reservationOutputPort.update(new Reservation(reservation.getId(), reservation.getStudentId(), reservation.getSpaceId(),
                ReservationStatus.RELEASED.name(), reservation.getRequestedAt(), reservation.getApprovedAt(), LocalDateTime.now()));
    }
}
