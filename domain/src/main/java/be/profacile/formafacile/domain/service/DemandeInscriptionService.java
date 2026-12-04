package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.DemandeInscription;
import be.profacile.formafacile.domain.model.StatutDemande;
import java.util.List;
import be.profacile.formafacile.domain.dto.request.CreationDemandeRequest;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface DemandeInscriptionService {

    /** UC formulaire visiteur / état initial NOUVELLE. */
    DemandeInscription creer(Long formationId, CreationDemandeRequest request);

    /** UC suivi administratif / filtre de statut. */
    List<DemandeInscription> rechercher(StatutDemande statut, String emailAuthentifie);

    /** Diagramme d’états demande / annulation avec trace interne. */
    DemandeInscription changerStatut(Long id, StatutDemande cible, String motif, String emailAuthentifie);
}
