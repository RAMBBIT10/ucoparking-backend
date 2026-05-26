package co.edu.uco.ucoparking.features.student.registernewstudent.application.usecase.mapper;

import co.edu.uco.ucoparking.crosscutting.helper.TextHelper;
import co.edu.uco.ucoparking.crosscutting.helper.UUIDHelper;
import co.edu.uco.ucoparking.domain.model.Student;
import co.edu.uco.ucoparking.features.student.registernewstudent.application.usecase.domain.RegisterNewStudentDomain;
import org.springframework.stereotype.Component;

@Component
public class RegisterNewStudentUseCaseMapper {

    public Student toStudent(RegisterNewStudentDomain domain) {
        return new Student(
                UUIDHelper.generate(),
                TextHelper.trim(domain.getIdentification()),
                TextHelper.trim(domain.getName()),
                TextHelper.trim(domain.getLastName()),
                TextHelper.trim(domain.getEmail()),
                TextHelper.trim(domain.getPhoneNumber()),
                TextHelper.toUpperCase(domain.getCarPlate()),
                TextHelper.trim(domain.getCarType()),
                TextHelper.toUpperCase(domain.getRole())
        );
    }
}
