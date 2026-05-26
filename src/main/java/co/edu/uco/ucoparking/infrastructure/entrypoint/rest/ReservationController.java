package co.edu.uco.ucoparking.infrastructure.entrypoint.rest;

import co.edu.uco.ucoparking.application.outputport.ReservationOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport.ApproveReservationInput;
import co.edu.uco.ucoparking.features.reservation.approvereservation.application.inputport.dto.ApproveReservationResponseDto;
import co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport.RejectReservationInput;
import co.edu.uco.ucoparking.features.reservation.rejectreservation.application.inputport.dto.RejectReservationResponseDto;
import co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport.ReleaseReservationInput;
import co.edu.uco.ucoparking.features.reservation.releasereservation.application.inputport.dto.ReleaseReservationResponseDto;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.RequestReservationInput;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto.RequestReservationDto;
import co.edu.uco.ucoparking.features.reservation.requestreservation.application.inputport.dto.ReservationResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final RequestReservationInput requestReservationInput;
    private final ApproveReservationInput approveReservationInput;
    private final RejectReservationInput rejectReservationInput;
    private final ReleaseReservationInput releaseReservationInput;
    private final ReservationOutputPort reservationOutputPort;

    public ReservationController(RequestReservationInput requestReservationInput,
                                  ApproveReservationInput approveReservationInput,
                                  RejectReservationInput rejectReservationInput,
                                  ReleaseReservationInput releaseReservationInput,
                                  ReservationOutputPort reservationOutputPort) {
        this.requestReservationInput = requestReservationInput;
        this.approveReservationInput = approveReservationInput;
        this.rejectReservationInput = rejectReservationInput;
        this.releaseReservationInput = releaseReservationInput;
        this.reservationOutputPort = reservationOutputPort;
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDto> request(@RequestBody RequestReservationDto request) {
        var response = requestReservationInput.execute(request);
        return ResponseEntity.created(URI.create("/api/v1/reservations/" + response.getId())).body(response);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public ResponseEntity<List<ReservationResponseDto>> findAll() {
        var response = reservationOutputPort.findAll().stream()
                .map(r -> new ReservationResponseDto(r.getId(), r.getStudentId(), r.getSpaceId(),
                        r.getStatus(), r.getRequestedAt(), r.getApprovedAt(), r.getReleasedAt()))
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/pending")
    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public ResponseEntity<List<ReservationResponseDto>> findPending() {
        var response = reservationOutputPort.findByStatus("PENDING").stream()
                .map(r -> new ReservationResponseDto(r.getId(), r.getStudentId(), r.getSpaceId(),
                        r.getStatus(), r.getRequestedAt(), r.getApprovedAt(), r.getReleasedAt()))
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> findById(@PathVariable UUID id) {
        var r = reservationOutputPort.findById(id)
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.RESERVATION_NOT_FOUND.getMessage()));
        return ResponseEntity.ok(new ReservationResponseDto(r.getId(), r.getStudentId(), r.getSpaceId(),
                r.getStatus(), r.getRequestedAt(), r.getApprovedAt(), r.getReleasedAt()));
    }

    @PatchMapping("/{id}/approve")
    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public ResponseEntity<ApproveReservationResponseDto> approve(@PathVariable UUID id) {
        return ResponseEntity.ok(approveReservationInput.execute(id));
    }

    @PatchMapping("/{id}/reject")
    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public ResponseEntity<RejectReservationResponseDto> reject(@PathVariable UUID id) {
        return ResponseEntity.ok(rejectReservationInput.execute(id));
    }

    @PatchMapping("/{id}/release")
    public ResponseEntity<ReleaseReservationResponseDto> release(@PathVariable UUID id) {
        return ResponseEntity.ok(releaseReservationInput.execute(id));
    }
}
