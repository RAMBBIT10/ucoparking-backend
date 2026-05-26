package co.edu.uco.ucoparking.infrastructure.persistence.mapper;
import co.edu.uco.ucoparking.domain.model.Student;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity.StudentJPAEntity;
import org.springframework.stereotype.Component;
@Component
public class StudentMapperJPA {
    public StudentJPAEntity toJpaEntity(Student s) {
        return new StudentJPAEntity(s.getId(), s.getIdentification(), s.getName(), s.getLastName(),
                s.getEmail(), s.getPhoneNumber(), s.getCarPlate(), s.getCarType(), s.getRole());
    }
    public Student toDomainEntity(StudentJPAEntity e) {
        return new Student(e.getId(), e.getIdentification(), e.getName(), e.getLastName(),
                e.getEmail(), e.getPhoneNumber(), e.getCarPlate(), e.getCarType(), e.getRole());
    }
}
