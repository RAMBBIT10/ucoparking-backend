package co.edu.uco.ucoparking.infrastructure.persistence.repository.sql;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity.ReservationJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List; import java.util.UUID;
public interface ReservationJpaRepository extends JpaRepository<ReservationJPAEntity, UUID> {
    List<ReservationJPAEntity> findByStatus(String status);
    @Query("SELECT COUNT(r) > 0 FROM ReservationJPAEntity r WHERE r.studentId = :studentId AND r.status IN ('PENDING','APPROVED')")
    boolean existsActiveByStudentId(UUID studentId);
    @Query("SELECT COUNT(r) > 0 FROM ReservationJPAEntity r WHERE r.spaceId = :spaceId AND r.status IN ('PENDING','APPROVED')")
    boolean existsActiveBySpaceId(UUID spaceId);
}
