package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.impl;
import co.edu.uco.ucoparking.application.outputport.ParkingSpaceOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.CreateNewSpaceUseCase;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.domain.CreateNewSpaceDomain;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.mapper.CreateNewSpaceUseCaseMapper;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.validator.CreateNewSpaceValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class CreateNewSpaceUseCaseImpl implements CreateNewSpaceUseCase {
    private final ParkingSpaceOutputPort spaceOutputPort;
    private final CreateNewSpaceValidator validator;
    private final CreateNewSpaceUseCaseMapper mapper;
    public CreateNewSpaceUseCaseImpl(ParkingSpaceOutputPort spaceOutputPort, CreateNewSpaceValidator validator, CreateNewSpaceUseCaseMapper mapper) {
        this.spaceOutputPort = spaceOutputPort; this.validator = validator; this.mapper = mapper;
    }
    @Override @Transactional
    public ParkingSpace execute(CreateNewSpaceDomain domain) {
        validator.validate(domain);
        ParkingSpace space = mapper.toSpace(domain);
        if (spaceOutputPort.existsBySpaceNumber(space.getSpaceNumber()))
            throw new UcoParkingException(MessagesEnum.SPACE_ALREADY_EXISTS.getMessage());
        return spaceOutputPort.create(space);
    }
}
