package co.edu.uco.ucoparking.application.outputport;

import co.edu.uco.ucoparking.domain.model.Student;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentOutputPort {
    Student create(Student student);
    Optional<Student> findById(UUID id);
    List<Student> findAll();
    Student update(UUID id, Student student);
    void deleteById(UUID id);
    boolean existsByIdentification(String identification);
}
