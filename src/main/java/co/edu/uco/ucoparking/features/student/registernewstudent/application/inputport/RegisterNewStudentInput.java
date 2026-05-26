package co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport;

import co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.dto.RegisterNewStudentDto;
import co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.dto.StudentResponseDto;

public interface RegisterNewStudentInput {
    StudentResponseDto execute(RegisterNewStudentDto data);
}
