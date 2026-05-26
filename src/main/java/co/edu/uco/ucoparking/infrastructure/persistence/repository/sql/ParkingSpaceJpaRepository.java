package co.edu.uco.ucoparking.infrastructure.persistence.repository.sql;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity.ParkingSpaceJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; import java.util.UUID;
public interface ParkingSpaceJpaRepository extends JpaRepository<ParkingSpaceJPAEntity, UUID> {
    List<ParkingSpaceJPAEntity> findByStatus(String status);
    boolean existsBySpaceNumber(String spaceNumber);
}
