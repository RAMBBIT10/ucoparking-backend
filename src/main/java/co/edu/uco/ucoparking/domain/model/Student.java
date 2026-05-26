package co.edu.uco.ucoparking.domain.model;

import java.util.UUID;

public class Student {

    private UUID id;
    private String identification;
    private String name;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String carPlate;
    private String carType;
    private String role;

    public Student(UUID id, String identification, String name, String lastName,
                   String email, String phoneNumber, String carPlate, String carType, String role) {
        setId(id);
        setIdentification(identification);
        setName(name);
        setLastName(lastName);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        setCarPlate(carPlate);
        setCarType(carType);
        setRole(role);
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

    private void setId(UUID id) {
        if (id == null) throw new IllegalArgumentException("El id del estudiante es obligatorio.");
        this.id = id;
    }

    private void setIdentification(String identification) {
        if (identification == null || identification.trim().isEmpty())
            throw new IllegalArgumentException("La identificación es obligatoria.");
        this.identification = identification.trim();
    }

    private void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("El nombre es obligatorio.");
        this.name = name.trim();
    }

    private void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty())
            throw new IllegalArgumentException("El apellido es obligatorio.");
        this.lastName = lastName.trim();
    }

    private void setEmail(String email) {
        if (email == null || email.trim().isEmpty())
            throw new IllegalArgumentException("El correo es obligatorio.");
        this.email = email.trim();
    }

    private void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty())
            throw new IllegalArgumentException("El teléfono es obligatorio.");
        this.phoneNumber = phoneNumber.trim();
    }

    private void setCarPlate(String carPlate) {
        if (carPlate == null || carPlate.trim().isEmpty())
            throw new IllegalArgumentException("La placa del vehículo es obligatoria.");
        this.carPlate = carPlate.trim().toUpperCase();
    }

    private void setCarType(String carType) {
        if (carType == null || carType.trim().isEmpty())
            throw new IllegalArgumentException("El tipo de vehículo es obligatorio.");
        this.carType = carType.trim();
    }

    private void setRole(String role) {
        if (role == null || role.trim().isEmpty())
            throw new IllegalArgumentException("El rol es obligatorio.");
        this.role = role.trim().toUpperCase();
    }
}
