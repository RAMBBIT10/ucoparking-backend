package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto.CreateNewSpaceDto;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto.ParkingSpaceResponseDto;
public interface CreateNewSpaceInput {
    ParkingSpaceResponseDto execute(CreateNewSpaceDto data);
}
