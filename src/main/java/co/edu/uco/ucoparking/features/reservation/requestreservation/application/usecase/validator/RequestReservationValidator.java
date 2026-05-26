package co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.validator;
import co.edu.uco.ucoparking.application.usecase.validator.Validator;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.helper.ObjectHelper;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.usecase.domain.RequestReservationDomain;
import org.springframework.stereotype.Component;
@Component
public class RequestReservationValidator implements Validator<RequestReservationDomain> {
    @Override
    public void validate(RequestReservationDomain domain) {
        if (ObjectHelper.isNull(domain.getStudentId()))
            throw new UcoParkingException(MessagesEnum.RESERVATION_STUDENT_REQUIRED.getMessage());
        if (ObjectHelper.isNull(domain.getSpaceId()))
            throw new UcoParkingException(MessagesEnum.RESERVATION_SPACE_REQUIRED.getMessage());
    }
}
