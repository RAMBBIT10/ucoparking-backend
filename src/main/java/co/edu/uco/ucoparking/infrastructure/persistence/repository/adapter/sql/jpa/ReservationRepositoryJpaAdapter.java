package co.edu.uco.ucoparking.infrastructure.persistence.repository.adapter.sql.jpa;
import co.edu.uco.ucoparking.application.outputport.ReservationOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.domain.model.Reservation;
import co.edu.uco.ucoparking.infrastructure.persistence.mapper.ReservationMapperJPA;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.ReservationJpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List; import java.util.Optional; import java.util.UUID;
@Repository
public class ReservationRepositoryJpaAdapter implements ReservationOutputPort {
    private final ReservationJpaRepository jpaRepository;
    private final ReservationMapperJPA mapper;
    public ReservationRepositoryJpaAdapter(ReservationJpaRepository jpaRepository, ReservationMapperJPA mapper) {
        this.jpaRepository = jpaRepository; this.mapper = mapper;
    }
    @Override public Reservation create(Reservation r) { return mapper.toDomainEntity(jpaRepository.save(mapper.toJpaEntity(r))); }
    @Override public Optional<Reservation> findById(UUID id) { return jpaRepository.findById(id).map(mapper::toDomainEntity); }
    @Override public List<Reservation> findAll() { return jpaRepository.findAll().stream().map(mapper::toDomainEntity).toList(); }
    @Override public List<Reservation> findByStatus(String status) { return jpaRepository.findByStatus(status).stream().map(mapper::toDomainEntity).toList(); }
    @Override public Reservation update(Reservation r) {
        if (!jpaRepository.existsById(r.getId())) throw new UcoParkingException(MessagesEnum.RESERVATION_NOT_FOUND.getMessage());
        return mapper.toDomainEntity(jpaRepository.save(mapper.toJpaEntity(r)));
    }
    @Override public boolean existsActiveByStudentId(UUID studentId) { return jpaRepository.existsActiveByStudentId(studentId); }
    @Override public boolean existsActiveBySpaceId(UUID spaceId) { return jpaRepository.existsActiveBySpaceId(spaceId); }
}
