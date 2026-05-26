package co.edu.uco.ucoparking.features.reservation.approvereservation.application.usecase.impl;
import co.edu.uco.ucoparking.application.outputport.ParkingSpaceOutputPort;
import co.edu.uco.ucoparking.application.outputport.ReservationOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.domain.model.Reservation;
import co.edu.uco.ucoparking.domain.model.ReservationStatus;
import co.edu.uco.ucoparking.domain.model.SpaceStatus;
import co.edu.uco.ucoparking.features.reservation.approvereservation.application.usecase.ApproveReservationUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime; import java.util.UUID;
@Service
public class ApproveReservationUseCaseImpl implements ApproveReservationUseCase {
    private final ReservationOutputPort reservationOutputPort;
    private final ParkingSpaceOutputPort spaceOutputPort;
    public ApproveReservationUseCaseImpl(ReservationOutputPort reservationOutputPort, ParkingSpaceOutputPort spaceOutputPort) {
        this.reservationOutputPort = reservationOutputPort; this.spaceOutputPort = spaceOutputPort;
    }
    @Override @Transactional
    public Reservation execute(UUID reservationId) {
        var reservation = reservationOutputPort.findById(reservationId)
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.RESERVATION_NOT_FOUND.getMessage()));
        if (!reservation.getStatus().equals(ReservationStatus.PENDING.name()))
            throw new UcoParkingException(MessagesEnum.RESERVATION_NOT_PENDING.getMessage());
        var space = spaceOutputPort.findById(reservation.getSpaceId())
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.SPACE_NOT_FOUND.getMessage()));
        var updatedSpace = new ParkingSpace(space.getId(), space.getSpaceNumber(), SpaceStatus.OCCUPIED.name(), space.getLocation(), space.getVehicleType());
        spaceOutputPort.update(updatedSpace);
        var updated = new Reservation(reservation.getId(), reservation.getStudentId(), reservation.getSpaceId(),
                ReservationStatus.APPROVED.name(), reservation.getRequestedAt(), LocalDateTime.now(), null);
        return reservationOutputPort.update(updated);
    }
}
