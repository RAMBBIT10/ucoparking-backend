package co.edu.uco.ucoparking.features.student.registernewstudent.application.usecase.domain;

public class RegisterNewStudentDomain {

    private String identification;
    private String name;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String carPlate;
    private String carType;
    private String role;

    public RegisterNewStudentDomain() {}

    public String getIdentification() { return identification; }
    public void setIdentification(String identification) { this.identification = identification; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getCarPlate() { return carPlate; }
    public void setCarPlate(String carPlate) { this.carPlate = carPlate; }
    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
