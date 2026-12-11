package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.DemandeInscription;
import be.profacile.formafacile.domain.model.StatutDemande;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DemandeInscriptionRepository extends JpaRepository<DemandeInscription, Long> {
    List<DemandeInscription> findByStatut(StatutDemande value);

    @org.springframework.data.jpa.repository.Lock(
            jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
    @org.springframework.data.jpa.repository.Query(
            "select x from DemandeInscription x where x.id = :id")
    java.util.Optional<DemandeInscription> findForModification(
            @org.springframework.data.repository.query.Param("id") Long id);
}
