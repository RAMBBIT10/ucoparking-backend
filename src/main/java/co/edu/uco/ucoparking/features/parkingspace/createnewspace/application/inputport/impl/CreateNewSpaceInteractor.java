package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.impl;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.CreateNewSpaceInput;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto.CreateNewSpaceDto;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto.ParkingSpaceResponseDto;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.mapper.CreateNewSpaceMapper;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.CreateNewSpaceUseCase;
import org.springframework.stereotype.Service;
@Service
public class CreateNewSpaceInteractor implements CreateNewSpaceInput {
    private final CreateNewSpaceUseCase useCase;
    private final CreateNewSpaceMapper mapper;
    public CreateNewSpaceInteractor(CreateNewSpaceUseCase useCase, CreateNewSpaceMapper mapper) {
        this.useCase = useCase; this.mapper = mapper;
    }
    @Override
    public ParkingSpaceResponseDto execute(CreateNewSpaceDto data) {
        var domain = mapper.toDomain(data);
        var saved = useCase.execute(domain);
        return toResponse(saved);
    }
    private ParkingSpaceResponseDto toResponse(ParkingSpace space) {
        return new ParkingSpaceResponseDto(space.getId(), space.getSpaceNumber(), space.getStatus(), space.getLocation(), space.getVehicleType());
    }
}
