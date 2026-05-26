package co.edu.uco.ucoparking.infrastructure.persistence.mapper;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity.ParkingSpaceJPAEntity;
import org.springframework.stereotype.Component;
@Component
public class ParkingSpaceMapperJPA {
    public ParkingSpaceJPAEntity toJpaEntity(ParkingSpace s) {
        return new ParkingSpaceJPAEntity(s.getId(), s.getSpaceNumber(), s.getStatus(), s.getLocation(), s.getVehicleType());
    }
    public ParkingSpace toDomainEntity(ParkingSpaceJPAEntity e) {
        return new ParkingSpace(e.getId(), e.getSpaceNumber(), e.getStatus(), e.getLocation(), e.getVehicleType());
    }
}
