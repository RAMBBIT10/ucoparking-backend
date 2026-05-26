package co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.impl;
import co.edu.uco.ucoparking.application.outputport.ParkingSpaceOutputPort;
import co.edu.uco.ucoparking.application.outputport.ReservationOutputPort;
import co.edu.uco.ucoparking.application.outputport.StudentOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.helper.UUIDHelper;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.domain.model.Reservation;
import co.edu.uco.ucoparking.domain.model.ReservationStatus;
import co.edu.uco.ucoparking.domain.model.SpaceStatus;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.RequestReservationUseCase;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.domain.RequestReservationDomain;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.validator.RequestReservationValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
@Service
public class RequestReservationUseCaseImpl implements RequestReservationUseCase {
    private final ReservationOutputPort reservationOutputPort;
    private final StudentOutputPort studentOutputPort;
    private final ParkingSpaceOutputPort spaceOutputPort;
    private final RequestReservationValidator validator;
    public RequestReservationUseCaseImpl(ReservationOutputPort reservationOutputPort,
                                          StudentOutputPort studentOutputPort,
                                          ParkingSpaceOutputPort spaceOutputPort,
                                          RequestReservationValidator validator) {
        this.reservationOutputPort = reservationOutputPort;
        this.studentOutputPort = studentOutputPort;
        this.spaceOutputPort = spaceOutputPort;
        this.validator = validator;
    }
    @Override @Transactional
    public Reservation execute(RequestReservationDomain domain) {
        validator.validate(domain);
        studentOutputPort.findById(domain.getStudentId())
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.STUDENT_NOT_FOUND.getMessage()));
        if (reservationOutputPort.existsActiveByStudentId(domain.getStudentId()))
            throw new UcoParkingException(MessagesEnum.STUDENT_HAS_ACTIVE_RESERVATION.getMessage());
        ParkingSpace space = spaceOutputPort.findById(domain.getSpaceId())
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.SPACE_NOT_FOUND.getMessage()));
        if (!space.getStatus().equals(SpaceStatus.AVAILABLE.name()))
            throw new UcoParkingException(MessagesEnum.SPACE_NOT_AVAILABLE.getMessage());
        if (reservationOutputPort.existsActiveBySpaceId(domain.getSpaceId()))
            throw new UcoParkingException(MessagesEnum.RESERVATION_ALREADY_ACTIVE.getMessage());
        var updatedSpace = new ParkingSpace(space.getId(), space.getSpaceNumber(), SpaceStatus.PENDING.name(), space.getLocation(), space.getVehicleType());
        spaceOutputPort.update(updatedSpace);
        var reservation = new Reservation(UUIDHelper.generate(), domain.getStudentId(), domain.getSpaceId(),
                ReservationStatus.PENDING.name(), LocalDateTime.now(), null, null);
        return reservationOutputPort.create(reservation);
    }
}
