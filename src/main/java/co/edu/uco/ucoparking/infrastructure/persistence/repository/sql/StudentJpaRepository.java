package co.edu.uco.ucoparking.infrastructure.persistence.repository.sql;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity.StudentJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; import java.util.UUID;
public interface StudentJpaRepository extends JpaRepository<StudentJPAEntity, UUID> {
    Optional<StudentJPAEntity> findByIdentification(String identification);
    boolean existsByIdentification(String identification);
}
