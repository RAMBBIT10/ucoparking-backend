package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.usecase.domain.CreateNewSpaceDomain;
public interface CreateNewSpaceUseCase {
    ParkingSpace execute(CreateNewSpaceDomain domain);
}
