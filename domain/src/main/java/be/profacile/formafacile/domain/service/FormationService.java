package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.Formation;
import java.util.List;
import be.profacile.formafacile.domain.dto.request.EditionFormationRequest;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface FormationService {

    /** UC catalogue public / état PUBLIEE. */
    List<Formation> rechercherPubliees();

    /** UC détail formation / identifiant public slug. */
    Formation consulterPubliee(String slug);

    /** UC rédiger une formation / état initial BROUILLON. */
    Formation creer(EditionFormationRequest request, String emailAuthentifie);

    /** Activité modifier une formation / PATCH contrôlé. */
    Formation modifier(Long id, EditionFormationRequest request, String emailAuthentifie);

    /** Diagramme d’états BROUILLON/DEPUBLIEE → PUBLIEE. */
    Formation publier(Long id, String emailAuthentifie);

    /** Diagramme d’états PUBLIEE → DEPUBLIEE. */
    Formation depublier(Long id, String emailAuthentifie);
}
