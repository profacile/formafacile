package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.DemandeInscription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import be.profacile.formafacile.domain.model.StatutDemande;

public interface DemandeInscriptionRepository extends JpaRepository<DemandeInscription, Long> {
    List<DemandeInscription> findByStatut(StatutDemande value);
}
