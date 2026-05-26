package co.edu.uco.ucoparking.features.student.registernewstudent.application.inputport.dto;

import java.util.UUID;

public class StudentResponseDto {

    private UUID id;
    private String identification;
    private String name;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String carPlate;
    private String carType;
    private String role;

    public StudentResponseDto(UUID id, String identification, String name, String lastName,
                               String email, String phoneNumber, String carPlate, String carType, String role) {
        this.id = id;
        this.identification = identification;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.carPlate = carPlate;
        this.carType = carType;
        this.role = role;
    }

    public UUID getId() { return id; }
    public String getIdentification() { return identification; }
    public String getName() { return name; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getCarPlate() { return carPlate; }
    public String getCarType() { return carType; }
    public String getRole() { return role; }
}
