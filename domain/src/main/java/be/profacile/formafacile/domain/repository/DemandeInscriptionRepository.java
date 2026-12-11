package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.DemandeInscription;
import be.profacile.formafacile.domain.model.StatutDemande;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DemandeInscriptionRepository extends JpaRepository<DemandeInscription, Long> {
    List<DemandeInscription> findByStatut(StatutDemande value);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select x from DemandeInscription x where x.id = :id")
    Optional<DemandeInscription> findForModification(@Param("id") Long id);
}
