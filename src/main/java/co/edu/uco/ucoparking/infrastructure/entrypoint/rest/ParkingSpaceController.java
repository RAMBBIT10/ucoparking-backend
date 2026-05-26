package co.edu.uco.ucoparking.infrastructure.entrypoint.rest;

import co.edu.uco.ucoparking.application.outputport.ParkingSpaceOutputPort;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.CreateNewSpaceInput;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto.CreateNewSpaceDto;
import co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto.ParkingSpaceResponseDto;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/spaces")
public class ParkingSpaceController {

    private final CreateNewSpaceInput createNewSpaceInput;
    private final ParkingSpaceOutputPort spaceOutputPort;

    public ParkingSpaceController(CreateNewSpaceInput createNewSpaceInput, ParkingSpaceOutputPort spaceOutputPort) {
        this.createNewSpaceInput = createNewSpaceInput;
        this.spaceOutputPort = spaceOutputPort;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public ResponseEntity<ParkingSpaceResponseDto> create(@RequestBody CreateNewSpaceDto request) {
        var response = createNewSpaceInput.execute(request);
        return ResponseEntity.created(URI.create("/api/v1/spaces/" + response.getId())).body(response);
    }

    @GetMapping
    @Cacheable("spaces")
    public ResponseEntity<List<ParkingSpaceResponseDto>> findAll() {
        var response = spaceOutputPort.findAll().stream()
                .map(s -> new ParkingSpaceResponseDto(s.getId(), s.getSpaceNumber(), s.getStatus(), s.getLocation(), s.getVehicleType()))
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/available")
    @Cacheable("availableSpaces")
    public ResponseEntity<List<ParkingSpaceResponseDto>> findAvailable() {
        var response = spaceOutputPort.findByStatus("AVAILABLE").stream()
                .map(s -> new ParkingSpaceResponseDto(s.getId(), s.getSpaceNumber(), s.getStatus(), s.getLocation(), s.getVehicleType()))
                .toList();
        return ResponseEntity.ok(response);
    }
}
