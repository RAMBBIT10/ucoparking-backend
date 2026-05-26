package co.edu.uco.ucoparking.infrastructure.persistence.mapper;
import co.edu.uco.ucoparking.domain.model.Reservation;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.entity.ReservationJPAEntity;
import org.springframework.stereotype.Component;
@Component
public class ReservationMapperJPA {
    public ReservationJPAEntity toJpaEntity(Reservation r) {
        return new ReservationJPAEntity(r.getId(), r.getStudentId(), r.getSpaceId(), r.getStatus(),
                r.getRequestedAt(), r.getApprovedAt(), r.getReleasedAt());
    }
    public Reservation toDomainEntity(ReservationJPAEntity e) {
        return new Reservation(e.getId(), e.getStudentId(), e.getSpaceId(), e.getStatus(),
                e.getRequestedAt(), e.getApprovedAt(), e.getReleasedAt());
    }
}
