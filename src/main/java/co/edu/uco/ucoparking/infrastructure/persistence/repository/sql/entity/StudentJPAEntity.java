package co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "students")
public class StudentJPAEntity {

    @Id
    @Column(name = "id", columnDefinition = "uuid")
    private UUID id;

    @Column(name = "identification", nullable = false, unique = true, length = 30)
    private String identification;

    @Column(name = "name", nullable = false, length = 80)
    private String name;

    @Column(name = "last_name", nullable = false, length = 80)
    private String lastName;

    @Column(name = "email", nullable = false, length = 120)
    private String email;

    @Column(name = "phone_number", nullable = false, length = 30)
    private String phoneNumber;

    @Column(name = "car_plate", nullable = false, unique = true, length = 10)
    private String carPlate;

    @Column(name = "car_type", nullable = false, length = 30)
    private String carType;

    @Column(name = "role", nullable = false, length = 20)
    private String role;

    public StudentJPAEntity() {}

    public StudentJPAEntity(UUID id, String identification, String name, String lastName,
                             String email, String phoneNumber, String carPlate, String carType, String role) {
        this.id = id; this.identification = identification; this.name = name;
        this.lastName = lastName; this.email = email; this.phoneNumber = phoneNumber;
        this.carPlate = carPlate; this.carType = carType; this.role = role;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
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
