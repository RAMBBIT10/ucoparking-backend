package co.edu.uco.ucoparking.features.student.registernewstudent.application.usecase.validator;

import co.edu.uco.ucoparking.application.usecase.validator.Validator;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.helper.EmailHelper;
import co.edu.uco.ucoparking.crosscutting.helper.TextHelper;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.features.student.registernewstudent.application.usecase.domain.RegisterNewStudentDomain;
import org.springframework.stereotype.Component;

@Component
public class RegisterNewStudentValidator implements Validator<RegisterNewStudentDomain> {

    @Override
    public void validate(RegisterNewStudentDomain domain) {
        if (TextHelper.isNullOrBlank(domain.getIdentification()))
            throw new UcoParkingException(MessagesEnum.STUDENT_IDENTIFICATION_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getName()))
            throw new UcoParkingException(MessagesEnum.STUDENT_NAME_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getLastName()))
            throw new UcoParkingException(MessagesEnum.STUDENT_LAST_NAME_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getEmail()))
            throw new UcoParkingException(MessagesEnum.STUDENT_EMAIL_REQUIRED.getMessage());
        if (!EmailHelper.isValid(domain.getEmail()))
            throw new UcoParkingException(MessagesEnum.STUDENT_EMAIL_INVALID.getMessage());
        if (TextHelper.isNullOrBlank(domain.getPhoneNumber()))
            throw new UcoParkingException(MessagesEnum.STUDENT_PHONE_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getCarPlate()))
            throw new UcoParkingException(MessagesEnum.STUDENT_CAR_PLATE_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getCarType()))
            throw new UcoParkingException(MessagesEnum.STUDENT_CAR_TYPE_REQUIRED.getMessage());
        if (TextHelper.isNullOrBlank(domain.getRole()))
            throw new UcoParkingException(MessagesEnum.STUDENT_ROLE_REQUIRED.getMessage());
    }
}
