package co.edu.uco.ucoparking.infrastructure.persistence.repository.adapter.sql.jpa;
import co.edu.uco.ucoparking.application.outputport.ParkingSpaceOutputPort;
import co.edu.uco.ucoparking.crosscutting.exception.UcoParkingException;
import co.edu.uco.ucoparking.crosscutting.messagescatalog.MessagesEnum;
import co.edu.uco.ucoparking.domain.model.ParkingSpace;
import co.edu.uco.ucoparking.infrastructure.persistence.mapper.ParkingSpaceMapperJPA;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.ParkingSpaceJpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List; import java.util.Optional; import java.util.UUID;
@Repository
public class ParkingSpaceRepositoryJpaAdapter implements ParkingSpaceOutputPort {
    private final ParkingSpaceJpaRepository jpaRepository;
    private final ParkingSpaceMapperJPA mapper;
    public ParkingSpaceRepositoryJpaAdapter(ParkingSpaceJpaRepository jpaRepository, ParkingSpaceMapperJPA mapper) {
        this.jpaRepository = jpaRepository; this.mapper = mapper;
    }
    @Override public ParkingSpace create(ParkingSpace space) { return mapper.toDomainEntity(jpaRepository.save(mapper.toJpaEntity(space))); }
    @Override public Optional<ParkingSpace> findById(UUID id) { return jpaRepository.findById(id).map(mapper::toDomainEntity); }
    @Override public List<ParkingSpace> findAll() { return jpaRepository.findAll().stream().map(mapper::toDomainEntity).toList(); }
    @Override public List<ParkingSpace> findByStatus(String status) { return jpaRepository.findByStatus(status).stream().map(mapper::toDomainEntity).toList(); }
    @Override public ParkingSpace update(ParkingSpace space) {
        if (!jpaRepository.existsById(space.getId())) throw new UcoParkingException(MessagesEnum.SPACE_NOT_FOUND.getMessage());
        return mapper.toDomainEntity(jpaRepository.save(mapper.toJpaEntity(space)));
    }
    @Override public boolean existsBySpaceNumber(String spaceNumber) { return jpaRepository.existsBySpaceNumber(spaceNumber); }
}
