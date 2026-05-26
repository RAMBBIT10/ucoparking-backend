package co.edu.uco.ucoparking.infrastructure.entrypoint.rest;

import co.edu.uco.ucoparking.application.outputport.StudentOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.RegisterNewStudentInput;
import co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.dto.RegisterNewStudentDto;
import co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.dto.StudentResponseDto;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final RegisterNewStudentInput registerNewStudentInput;
    private final StudentOutputPort studentOutputPort;

    public StudentController(RegisterNewStudentInput registerNewStudentInput, StudentOutputPort studentOutputPort) {
        this.registerNewStudentInput = registerNewStudentInput;
        this.studentOutputPort = studentOutputPort;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> create(@RequestBody RegisterNewStudentDto request) {
        var response = registerNewStudentInput.execute(request);
        return ResponseEntity.created(URI.create("/api/v1/students/" + response.getId())).body(response);
    }

    @GetMapping
    @Cacheable("students")
    public ResponseEntity<List<StudentResponseDto>> findAll() {
        var response = studentOutputPort.findAll().stream()
                .map(s -> new StudentResponseDto(s.getId(), s.getIdentification(), s.getName(), s.getLastName(),
                        s.getEmail(), s.getPhoneNumber(), s.getCarPlate(), s.getCarType(), s.getRole()))
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> findById(@PathVariable UUID id) {
        var student = studentOutputPort.findById(id)
                .orElseThrow(() -> new UcoParkingException(MessagesEnum.STUDENT_NOT_FOUND.getMessage()));
        return ResponseEntity.ok(new StudentResponseDto(student.getId(), student.getIdentification(),
                student.getName(), student.getLastName(), student.getEmail(), student.getPhoneNumber(),
                student.getCarPlate(), student.getCarType(), student.getRole()));
    }
}
