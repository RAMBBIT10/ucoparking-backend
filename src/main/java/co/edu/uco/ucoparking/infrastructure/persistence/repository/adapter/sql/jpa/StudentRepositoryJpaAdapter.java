package co.edu.uco.ucoparking.infrastructure.persistence.repository.adapter.sql.jpa;
import co.edu.uco.ucoparking.application.outputport.StudentOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.domain.model.Student;
import co.edu.uco.ucoparking.infrastructure.persistence.mapper.StudentMapperJPA;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.StudentJpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List; import java.util.Optional; import java.util.UUID;
@Repository
public class StudentRepositoryJpaAdapter implements StudentOutputPort {
    private final StudentJpaRepository jpaRepository;
    private final StudentMapperJPA mapper;
    public StudentRepositoryJpaAdapter(StudentJpaRepository jpaRepository, StudentMapperJPA mapper) {
        this.jpaRepository = jpaRepository; this.mapper = mapper;
    }
    @Override public Student create(Student student) { return mapper.toDomainEntity(jpaRepository.save(mapper.toJpaEntity(student))); }
    @Override public Optional<Student> findById(UUID id) { return jpaRepository.findById(id).map(mapper::toDomainEntity); }
    @Override public List<Student> findAll() { return jpaRepository.findAll().stream().map(mapper::toDomainEntity).toList(); }
    @Override public Student update(UUID id, Student student) {
        if (!jpaRepository.existsById(id)) throw new UcoParkingException(MessagesEnum.STUDENT_NOT_FOUND.getMessage());
        return mapper.toDomainEntity(jpaRepository.save(mapper.toJpaEntity(new Student(id, student.getIdentification(),
                student.getName(), student.getLastName(), student.getEmail(), student.getPhoneNumber(),
                student.getCarPlate(), student.getCarType(), student.getRole()))));
    }
    @Override public void deleteById(UUID id) {
        if (!jpaRepository.existsById(id)) throw new UcoParkingException(MessagesEnum.STUDENT_NOT_FOUND.getMessage());
        jpaRepository.deleteById(id);
    }
    @Override public boolean existsByIdentification(String identification) { return jpaRepository.existsByIdentification(identification); }
}
