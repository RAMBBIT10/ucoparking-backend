package co.edu.uco.ucoparking.features.parkingspace.createnewspace.application.inputport.dto;
public class CreateNewSpaceDto {
    private String spaceNumber;
    private String location;
    private String vehicleType;
    public CreateNewSpaceDto() {}
    public String getSpaceNumber() { return spaceNumber; }
    public void setSpaceNumber(String spaceNumber) { this.spaceNumber = spaceNumber; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
}
