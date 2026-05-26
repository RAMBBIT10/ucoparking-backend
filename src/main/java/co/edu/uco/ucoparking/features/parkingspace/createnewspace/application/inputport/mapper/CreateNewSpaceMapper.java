package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.mapper;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto.CreateNewSpaceDto;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.domain.CreateNewSpaceDomain;
import org.springframework.stereotype.Component;
@Component
public class CreateNewSpaceMapper {
    public CreateNewSpaceDomain toDomain(CreateNewSpaceDto dto) {
        var domain = new CreateNewSpaceDomain();
        domain.setSpaceNumber(dto.getSpaceNumber());
        domain.setLocation(dto.getLocation());
        domain.setVehicleType(dto.getVehicleType());
        return domain;
    }
}
