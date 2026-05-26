package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.mapper;
import co.edu.uco.ucoparking.crosscutting.helper.TextHelper;
import co.edu.uco.ucoparking.crosscutting.helper.UUIDHelper;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.domain.model.SpaceStatus;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.domain.CreateNewSpaceDomain;
import org.springframework.stereotype.Component;
@Component
public class CreateNewSpaceUseCaseMapper {
    public ParkingSpace toSpace(CreateNewSpaceDomain domain) {
        return new ParkingSpace(UUIDHelper.generate(), TextHelper.toUpperCase(domain.getSpaceNumber()),
                SpaceStatus.AVAILABLE.name(), TextHelper.trim(domain.getLocation()), TextHelper.trim(domain.getVehicleType()));
    }
}
