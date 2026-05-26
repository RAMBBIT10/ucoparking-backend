package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.validator;
import co.edu.uco.ucoparking.application.usecase.validator.Validator;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.helper.TextHelper;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.domain.CreateNewSpaceDomain;
import org.springframework.stereotype.Component;
@Component
public class CreateNewSpaceValidator implements Validator<CreateNewSpaceDomain> {
    @Override
    public void validate(CreateNewSpaceDomain domain) {
        if (TextHelper.isNullOrBlank(domain.getSpaceNumber()))
            throw new UcoParkingException(MessagesEnum.SPACE_NUMBER_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getLocation()))
            throw new UcoParkingException(MessagesEnum.SPACE_LOCATION_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getVehicleType()))
            throw new UcoParkingException(MessagesEnum.SPACE_VEHICLE_TYPE_REQUIRED.getMessage());
    }
}
