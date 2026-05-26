package co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.mapper;

import co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.dto.RegisterNewStudentDto;
import co.edu.uco.ucoparking.features.student.registernewstudent.application.usecase.domain.RegisterNewStudentDomain;
import org.springframework.stereotype.Component;

@Component
public class RegisterNewStudentMapper {

    public RegisterNewStudentDomain toDomain(RegisterNewStudentDto dto) {
        var domain = new RegisterNewStudentDomain();
        domain.setIdentification(dto.getIdentification());
        domain.setName(dto.getName());
        domain.setLastName(dto.getLastName());
        domain.setEmail(dto.getEmail());
        domain.setPhoneNumber(dto.getPhoneNumber());
        domain.setCarPlate(dto.getCarPlate());
        domain.setCarType(dto.getCarType());
        domain.setRole(dto.getRole());
        return domain;
    }
}
